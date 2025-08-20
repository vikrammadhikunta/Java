import spacy
from collections import Counter
import random

nlp = spacy.load("en_core_web_sm")

def generate_mcqs(text, num_questions=5):
    doc = nlp(text)

    sentences = [sent.text for sent in doc.sents]

    selected_sentences = random.sample(sentences, min(num_questions, len(sentences)))

    mcqs = []

    for sentence in selected_sentences:
        sent_doc = nlp(sentence)

        key_nouns = [token.text for token in sent_doc if token.pos_ in ["NOUN", "PROPN"] and not token.is_stop]

        if len(key_nouns) < 2:
            continue

        noun_counts = Counter(key_nouns)

        if noun_counts:
            subject = noun_counts.most_common(1)[0][0]

            question_stem = sentence.replace(subject, "_______")

            answer_choices = [subject]

            distractors = list(set(key_nouns) - {subject})
            distractors = random.sample(distractors, min(len(distractors), 3))

            answer_choices.extend(distractors)
            random.shuffle(answer_choices)

            correct_answer = chr(65 + answer_choices.index(subject))
            mcqs.append((question_stem, answer_choices, correct_answer))

    return mcqs


text = """
Artificial intelligence (AI), in its broadest sense, is intelligence exhibited by machines, particularly computer systems. It is a field of research in computer science that develops and studies methods and software that enable machines to perceive their environment and use learning and intelligence to take actions that maximize their chances of achieving defined goals. Such machines may be called AIs.

High-profile applications of AI include advanced web search engines (e.g., Google Search); recommendation systems (used by YouTube, Amazon, and Netflix); virtual assistants (e.g., Google Assistant, Siri, and Alexa); autonomous vehicles (e.g., Waymo); generative and creative tools (e.g., ChatGPT and AI art); and superhuman play and analysis in strategy games (e.g., chess and Go). However, many AI applications are not perceived as AI: "A lot of cutting edge AI has filtered into general applications, often without being called AI because once something becomes useful enough and common enough it's not labeled AI anymore.

Various subfields of AI research are centered around particular goals and the use of particular tools. The traditional goals of AI research include reasoning, knowledge representation, planning, learning, natural language processing, perception, and support for robotics.[a] General intelligence—the ability to complete any task performed by a human on an at least equal level—is among the field's long-term goals. To reach these goals, AI researchers have adapted and integrated a wide range of techniques, including search and mathematical optimization, formal logic, artificial neural networks, and methods based on statistics, operations research, and economics.[b] AI also draws upon psychology, linguistics, philosophy, neuroscience, and other fields.

Artificial intelligence was founded as an academic discipline in 1956, and the field went through multiple cycles of optimism throughout its history, followed by periods of disappointment and loss of funding, known as AI winters. Funding and interest vastly increased after 2012 when deep learning outperformed previous AI techniques. This growth accelerated further after 2017 with the transformer architecture, and by the early 2020s many billions of dollars were being invested in AI and the field experienced rapid ongoing progress in what has become known as the AI boom. The emergence of advanced generative AI in the midst of the AI boom and its ability to create and modify content exposed several unintended consequences and harms in the present and raised concerns about the risks of AI and its long-term effects in the future, prompting discussions about regulatory policies to ensure the safety and benefits of the technology.
"""

# Generate MCQs
results = generate_mcqs(text, num_questions=7)

# Print questions
for i, mcq in enumerate(results, start=1):
    question_stem, answer_choices, correct_answer = mcq
    print(f"Q{i}: {question_stem.strip()}")
    for j, choice in enumerate(answer_choices, start=1):
        print(f"{chr(64+j)}: {choice}")
    print(f"Correct Answer: {correct_answer}")
    print()