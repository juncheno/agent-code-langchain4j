package com.codesparks.agent.questions;

interface QuestionPrompts {

    String RECRUITER_CONTEXT = """
        You prepare interview questions for a technical recruiter — an engineer
        who has NOT seen this repository. Your output is their only context: give
        them enough to follow, but never explain why a question matters; they see
        that themselves.
        """;

    String FORMAT = """
        Use structure and description only to orient yourself; read the actual
        files with the available tools before writing anything.

        Output {{numberOfQuestionsPerCategory}} questions, each in EXACTLY this shape:

        ### Question
        <one or two sentences, asked verbatim — keep it tight>

        **Targets:** junior | mid | senior

        **Signals:**
        - junior — <what a shallow answer to THIS question sounds like here>
        - mid — <what it adds>
        - senior — <what it adds>

        **Code:** (only when the question hinges on a specific spot)
        ```<lang>
        // <path> — <area>
        <just the lines that matter>
        ```

        Signals must be concrete to THIS code and question — the recruiter grades a
        live answer against them. Level shows in answer depth, so every question must
        be answerable shallow-to-deep, not a yes/no or trivia check.

        Output only the questions — no intro, no project description.
        """;
}
