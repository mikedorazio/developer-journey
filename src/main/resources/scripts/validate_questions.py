
import argparse
import json
from pathlib import Path


def main():
    """Validate the structure and contents of a question-bank JSON file."""

    parser = argparse.ArgumentParser(
        description="Validate a Developer Journey question-bank JSON file."
    )

    parser.add_argument(
        "filename",
        help="Path to the question-bank JSON file."
    )

    args = parser.parse_args()
    question_file = Path(args.filename)

    if not question_file.is_file():
        parser.error(f"File not found: {question_file}")

    try:
        questions = json.loads(
            question_file.read_text(encoding="utf-8")
        )
    except json.JSONDecodeError as error:
        parser.error(f"Invalid JSON: {error}")

    if not isinstance(questions, list):
        parser.error("The JSON root must be a list of questions.")

    ids = [question.get("id") for question in questions]

    counts = {
        difficulty: sum(
            question.get("difficulty") == difficulty
            for question in questions
        )
        for difficulty in ["BEGINNER", "INTERMEDIATE", "ADVANCED"]
    }

    print(f"File: {question_file}")
    print(f"Questions: {len(questions)}")
    print(f"Unique IDs: {len(set(ids))}")
    print(f"Difficulty counts: {counts}")

    assert len(set(ids)) == len(ids), "Duplicate IDs found"
    assert all(isinstance(question, dict) for question in questions), \
        "Every question must be a JSON object"

    required_fields = [
        "id",
        "category",
        "topic",
        "difficulty",
        "question",
        "options",
        "correctAnswer",
        "explanation"
    ]

    for index, question in enumerate(questions, start=1):
        missing_fields = [
            field for field in required_fields
            if field not in question
        ]

        assert not missing_fields, (
            f"Question at position {index} is missing fields: "
            f"{missing_fields}"
        )

        assert question["difficulty"] in counts, (
            f"Question {question['id']} has an invalid difficulty"
        )

        assert isinstance(question["options"], list) \
            and len(question["options"]) >= 2, (
                f"Question {question['id']} has invalid options"
            )

        assert isinstance(question["correctAnswer"], int) \
            and not isinstance(question["correctAnswer"], bool) \
            and 0 <= question["correctAnswer"] < len(question["options"]), (
                f"Question {question['id']} has an invalid answer index"
            )

    print("Validation: PASSED")


if __name__ == "__main__":
    main()
