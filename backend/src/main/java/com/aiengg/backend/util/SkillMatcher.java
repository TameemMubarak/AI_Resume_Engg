package com.aiengg.backend.util;

import java.util.*;
import java.util.regex.Pattern;

public class SkillMatcher {

    private static final Map<String, List<String>> SKILL_ALIASES =
            new LinkedHashMap<>();

    static {
        SKILL_ALIASES.put("Java",
                List.of("java"));

        SKILL_ALIASES.put("Python",
                List.of("python"));

        SKILL_ALIASES.put("JavaScript",
                List.of("javascript", "js"));

        SKILL_ALIASES.put("TypeScript",
                List.of("typescript", "ts"));

        SKILL_ALIASES.put("React",
                List.of("react", "reactjs", "react.js"));

        SKILL_ALIASES.put("Spring Boot",
                List.of("spring boot", "springboot"));

        SKILL_ALIASES.put("Spring",
                List.of("spring framework"));

        SKILL_ALIASES.put("MySQL",
                List.of("mysql"));

        SKILL_ALIASES.put("SQL",
                List.of("sql", "structured query language"));

        SKILL_ALIASES.put("MongoDB",
                List.of("mongodb", "mongo db"));

        SKILL_ALIASES.put("Node.js",
                List.of("node.js", "nodejs", "node js"));

        SKILL_ALIASES.put("HTML",
                List.of("html", "html5"));

        SKILL_ALIASES.put("CSS",
                List.of("css", "css3"));

        SKILL_ALIASES.put("Bootstrap",
                List.of("bootstrap"));

        SKILL_ALIASES.put("REST API",
                List.of("rest api", "restful api",
                        "restful services", "rest services"));

        SKILL_ALIASES.put("Git",
                List.of("git"));

        SKILL_ALIASES.put("GitHub",
                List.of("github"));

        SKILL_ALIASES.put("Docker",
                List.of("docker"));

        SKILL_ALIASES.put("AWS",
                List.of("aws", "amazon web services"));

        SKILL_ALIASES.put("C",
                List.of("c programming"));

        SKILL_ALIASES.put("C++",
                List.of("c++", "cpp"));

        SKILL_ALIASES.put("C#",
                List.of("c#", "c sharp"));

        SKILL_ALIASES.put("Angular",
                List.of("angular", "angularjs"));

        SKILL_ALIASES.put("Vue.js",
                List.of("vue.js", "vuejs", "vue"));

        SKILL_ALIASES.put("PostgreSQL",
                List.of("postgresql", "postgres"));

        SKILL_ALIASES.put("Redis",
                List.of("redis"));

        SKILL_ALIASES.put("Jenkins",
                List.of("jenkins"));

        SKILL_ALIASES.put("Kubernetes",
                List.of("kubernetes", "k8s"));

        SKILL_ALIASES.put("Linux",
                List.of("linux"));

        SKILL_ALIASES.put("Machine Learning",
                List.of("machine learning", "ml"));

        SKILL_ALIASES.put("Data Structures",
                List.of("data structures", "dsa",
                        "data structures and algorithms"));
    }

    public static List<String> extractSkills(String text) {

        Set<String> detectedSkills = new LinkedHashSet<>();

        String normalizedText = text.toLowerCase();

        for (Map.Entry<String, List<String>> entry
                : SKILL_ALIASES.entrySet()) {

            String canonicalSkill = entry.getKey();

            for (String alias : entry.getValue()) {

                String regex = "(?<![a-z0-9])"
                        + Pattern.quote(alias.toLowerCase())
                        + "(?![a-z0-9])";

                if (Pattern.compile(regex)
                        .matcher(normalizedText)
                        .find()) {

                    detectedSkills.add(canonicalSkill);
                    break;
                }
            }
        }

        return new ArrayList<>(detectedSkills);
    }
}
