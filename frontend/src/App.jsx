import { useState } from "react";
import {
  FileText,
  Upload,
  Sparkles,
  CheckCircle2,
  XCircle,
  LoaderCircle,
  ArrowRight,
} from "lucide-react";

import {
  uploadResume,
  parseResume,
  matchResume,
} from "./services/resumeService";

function App() {
  const [file, setFile] = useState(null);
  const [resumeId, setResumeId] = useState(null);
  const [resumeData, setResumeData] = useState(null);
  const [jobDescription, setJobDescription] = useState("");
  const [matchData, setMatchData] = useState(null);

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [status, setStatus] = useState("");

  async function handleUpload() {
    if (!file) {
      setError("Please select a PDF resume.");
      return;
    }

    setLoading(true);
    setError("");
    setStatus("");
    setResumeData(null);
    setMatchData(null);

    try {
      const uploaded = await uploadResume(file);

      // Supports either an entity response or upload DTO response.
      const id = uploaded.id ?? uploaded.resumeId;

      if (!id) {
        throw new Error(
          "Upload succeeded, but the response did not contain a resume ID."
        );
      }

      setResumeId(id);

      const parsed = await parseResume(id);

      setResumeData(parsed);
      setStatus("Resume uploaded and parsed successfully.");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleMatch() {
    if (!resumeId) {
      setError("Upload your resume first.");
      return;
    }

    if (!jobDescription.trim()) {
      setError("Please enter the job description.");
      return;
    }

    setLoading(true);
    setError("");
    setMatchData(null);

    try {
      const result = await matchResume(
        resumeId,
        jobDescription
      );

      setMatchData(result);
      setStatus("Resume matching completed.");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="app">
      <nav className="navbar">
        <div className="brand">
          <div className="brand-icon">
            <FileText size={21} />
          </div>
          <span>Resume<span className="brand-highlight">Engineer</span></span>
        </div>

        <span className="nav-label">
          AI-powered career toolkit
        </span>
      </nav>

      <main className="main-container">
        <section className="hero">
          <div className="eyebrow">
            <Sparkles size={15} />
            YOUR NEXT CAREER MOVE
          </div>

          <h1>
            Make your resume
            <br />
            <span>work smarter.</span>
          </h1>

          <p>
            Upload your resume, compare it with a job description,
            and discover the skills that matter.
          </p>
        </section>

        <section className="workspace">
          <div className="panel upload-panel">
            <div className="panel-heading">
              <div>
                <span className="step-label">STEP 01</span>
                <h2>Your resume</h2>
              </div>

              <FileText size={22} />
            </div>

            <label className="upload-area">
              <input
                type="file"
                accept=".pdf,application/pdf"
                onChange={(event) => {
                  setFile(event.target.files?.[0] || null);
                  setResumeId(null);
                  setResumeData(null);
                  setMatchData(null);
                  setError("");
                  setStatus("");
                }}
              />

              <div className="upload-icon">
                <Upload size={25} />
              </div>

              <strong>
                {file ? file.name : "Drop your resume here"}
              </strong>

              <span>
                {file
                  ? `${(file.size / 1024).toFixed(1)} KB`
                  : "or click to browse · PDF only"}
              </span>
            </label>

            <button
              className="primary-button"
              onClick={handleUpload}
              disabled={loading || !file}
            >
              {loading ? (
                <>
                  <LoaderCircle className="spin" size={18} />
                  Processing...
                </>
              ) : (
                <>
                  Upload & analyze
                  <ArrowRight size={18} />
                </>
              )}
            </button>

            {resumeData && (
              <div className="success-card">
                <CheckCircle2 size={18} />
                <div>
                  <strong>Resume processed</strong>
                  <span>
                    {resumeData.skills?.length || 0} skills detected
                  </span>
                </div>
              </div>
            )}
          </div>

          <div className="panel jd-panel">
            <div className="panel-heading">
              <div>
                <span className="step-label">STEP 02</span>
                <h2>Job description</h2>
              </div>

              <Sparkles size={22} />
            </div>

            <textarea
              placeholder="Paste the job description here...

Example:
We are looking for a Java developer with Spring Boot, MySQL, REST API and React experience."
              value={jobDescription}
              onChange={(event) => {
                setJobDescription(event.target.value);
                setMatchData(null);
              }}
            />

            <button
              className="primary-button"
              onClick={handleMatch}
              disabled={loading || !resumeId || !jobDescription.trim()}
            >
              {loading ? (
                <>
                  <LoaderCircle className="spin" size={18} />
                  Matching...
                </>
              ) : (
                <>
                  Analyze compatibility
                  <ArrowRight size={18} />
                </>
              )}
            </button>

            {!resumeId && (
              <p className="helper-text">
                Upload your resume first to enable matching.
              </p>
            )}
          </div>
        </section>

        {error && (
          <div className="message error-message">
            <XCircle size={18} />
            {error}
          </div>
        )}

        {status && !error && (
          <div className="message success-message">
            <CheckCircle2 size={18} />
            {status}
          </div>
        )}

        {resumeData && (
          <section className="results-section">
            <div className="results-heading">
              <div>
                <span className="step-label">RESUME OVERVIEW</span>
                <h2>Detected skills</h2>
              </div>
            </div>

            <div className="skills-list">
              {resumeData.skills?.length ? (
                resumeData.skills.map((skill) => (
                  <span className="skill-tag" key={skill}>
                    {skill}
                  </span>
                ))
              ) : (
                <p>No recognized skills were detected.</p>
              )}
            </div>
          </section>
        )}

        {matchData && (
          <section className="results-section match-results">
            <div className="results-heading">
              <div>
                <span className="step-label">MATCH REPORT</span>
                <h2>Your compatibility</h2>
              </div>

              <div className="score">
                {matchData.matchPercentage}%
              </div>
            </div>

            <div className="score-track">
              <div
                className="score-fill"
                style={{
                  width: `${matchData.matchPercentage}%`,
                }}
              />
            </div>

            <div className="match-columns">
              <div>
                <h3>
                  <CheckCircle2 size={17} />
                  Matched skills
                </h3>

                <div className="skills-list">
                  {matchData.matchedSkills.map((skill) => (
                    <span className="skill-tag matched" key={skill}>
                      {skill}
                    </span>
                  ))}
                </div>
              </div>

              <div>
                <h3>
                  <XCircle size={17} />
                  Missing skills
                </h3>

                <div className="skills-list">
                  {matchData.missingSkills.map((skill) => (
                    <span className="skill-tag missing" key={skill}>
                      {skill}
                    </span>
                  ))}
                </div>
              </div>
            </div>

            <p className="helper-text">
              This percentage represents recognized skill coverage,
              not a guaranteed ATS score.
            </p>
          </section>
        )}
      </main>

      <footer>
        Built with React, Spring Boot & MySQL
      </footer>
    </div>
  );
}

export default App;
