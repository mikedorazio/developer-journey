
import json
from pathlib import Path

# Load the Java Fundamentals question bank.
question_file = Path("src/main/resources/questions/java-fundamentals.json")
questions = json.loads(question_file.read_text(encoding="utf-8"))

# Collect IDs and difficulty counts.
ids = [question["id"] for question in questions]

counts = {
    difficulty: sum(
        question["difficulty"] == difficulty
        for question in questions
    )
    for difficulty in ["BEGINNER", "INTERMEDIATE", "ADVANCED"]
}

# Display the results.
print(f"Questions: {len(questions)}")
print(f"Unique IDs: {len(set(ids))}")
print(f"Difficulty counts: {counts}")

# Validate the question bank.
assert len(questions) == 100, "Expected 100 questions"
assert len(set(ids)) == 100, "Duplicate IDs found"
assert sorted(ids) == list(range(1, 101)), "Unexpected or missing IDs"

assert all(
    question["category"] == "Java Fundamentals"
    for question in questions
), "Incorrect category found"

assert all(
    isinstance(question["options"], list)
    and len(question["options"]) >= 2
    for question in questions
), "Invalid options"

assert all(
    isinstance(question["correctAnswer"], int)
    and 0 <= question["correctAnswer"] < len(question["options"])
    for question in questions
), "Invalid answer index"

assert counts == {
    "BEGINNER": 40,
    "INTERMEDIATE": 30,
    "ADVANCED": 30
}, "Unexpected difficulty distribution"

print("Validation: PASSED")
