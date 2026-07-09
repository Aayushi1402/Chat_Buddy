# ChatBuddy — Java AI Chatbot (Task 3)

## Structure
```
src/chatbot/
  NLPProcessor.java   -> tokenizing, stemming, cosine similarity, Levenshtein
  KnowledgeBase.java  -> FAQ training data + rule-based patterns
  ChatEngine.java      -> core logic: rules -> NLP/ML match -> fallback + logging
  ChatBotGUI.java      -> Swing dark-theme GUI (real-time chat window)
  ConsoleMain.java     -> console fallback version
```

## How it meets the task
- **Java-based chatbot**: pure Java, no external libraries.
- **NLP techniques**: tokenization, stopword removal, stemming, cosine similarity (vector space model).
- **ML logic or rule-based answers**: both — fast regex rules for small talk + similarity-based matching for FAQs.
- **Trained on FAQs**: `KnowledgeBase.java` has 15+ FAQ pairs (Java, NLP, ML, OOP, etc.); unmatched questions are logged to `unknown_questions.txt` so it can be "retrained" later.
- **GUI**: dark-themed Swing chat window (Zerodha/Bloomberg-style) for real-time interaction.

## Compile & Run (GUI)
```bash
cd src
javac chatbot/*.java
java chatbot.ChatBotGUI
```

## Compile & Run (Console, if no display)
```bash
cd src
javac chatbot/*.java
java chatbot.ConsoleMain
```

## Extend it
- Add more FAQs in `KnowledgeBase.loadFAQs()`.
- Add more small-talk rules in `KnowledgeBase.loadRules()`.
- Tune `SIMILARITY_THRESHOLD` in `ChatEngine.java` (lower = more lenient matching).
