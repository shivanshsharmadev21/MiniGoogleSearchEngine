# Mini Google Search Engine

A Java-based console search engine built from scratch to demonstrate how the core components of a search engine work internally. The project focuses on **Information Retrieval, Data Structures, Algorithms, text processing, document indexing, relevance ranking, caching, spell correction, and search optimization**.

Instead of relying on an external search API, this project implements the major search operations using custom Java classes and data structures.

---

## 🚀 Features

### 🔎 1. Inverted Index

The core of the search engine is an **Inverted Index**.

Instead of scanning every document whenever a user searches for a word, the engine maintains a mapping between words and the documents in which they occur.

For example:

```text
java
 ├── Document 1
 │     ├── frequency: 9
 │     └── positions: [...]
 │
 └── Document 2
       ├── frequency: 1
       └── positions: [...]
```

Each posting stores:

- Document ID
- Word frequency
- Positions where the word occurs

This allows the engine to quickly locate documents containing a particular word.

---

### 📊 2. TF-IDF Ranking

Search results are ranked using **TF-IDF (Term Frequency-Inverse Document Frequency)**.

The system calculates:

**Term Frequency (TF):**

```text
TF = frequency of word / total words in document
```

**Inverse Document Frequency (IDF):**

```text
IDF = log(total documents / documents containing word)
```

The final relevance score is:

```text
TF-IDF = TF × IDF
```

Documents with a higher relevance score are displayed first.

This allows the search engine to distinguish between words that are common across many documents and words that are more relevant to a particular document.

---

### 🌳 3. Trie-Based Search Suggestions

A custom **Trie data structure** is used to generate search suggestions.

For example:

```text
User enters:

jav

Suggestion:

java
```

The Trie stores words character-by-character, making prefix-based searching efficient.

---

### ✏️ 4. Spell Correction

The search engine includes spell correction using **Levenshtein Distance**.

For example:

```text
Input:
jvaa

Suggested:
java
```

Levenshtein Distance measures the minimum number of insertions, deletions, or substitutions required to transform one word into another.

This allows the search engine to suggest likely corrections for misspelled queries.

---

### ⚡ 5. Search Cache

A dedicated search cache stores previously calculated search results.

For example:

```text
First search:

java
↓
Search Engine
↓
Calculate results
↓
Store in Cache


Second search:

java
↓
Cache
↓
Return existing results
```

This prevents unnecessary repeated ranking calculations and improves response time for frequently repeated queries.

The cache uses an access-ordered `LinkedHashMap` and maintains a fixed maximum size.

---

### 🕘 6. Search History

The engine maintains a history of recent searches.

Example:

```text
java
cloud
python
java
```

The history keeps the latest searches and supports commands for viewing and clearing search history.

---

### 📈 7. Search Statistics

The project tracks search-related statistics such as:

- Total searches
- Cache hits
- Cache hit rate
- Average search time
- Number of indexed documents
- Number of unique indexed words

Example:

```text
Documents      : 3
Unique Words   : ...
Total Searches : 5
Cache Hits     : 1
Cache Hit Rate : 20.00%
Average Search : ... ms
```

---

### 📝 8. Document Parsing

The `DocumentParser` loads `.txt` documents and converts them into structured `Document` objects.

Document metadata includes information such as:

- Document ID
- File name
- Content
- Word count
- File size
- Last modified time

---

### 🔤 9. Tokenization

The tokenizer converts raw document text into normalized searchable words.

The processing pipeline includes:

```text
Raw Text
   ↓
Normalization
   ↓
Tokenization
   ↓
Stop-word Filtering
   ↓
Searchable Terms
```

This creates cleaner and more useful data for the inverted index.

---

### 🛑 10. Stop-word Filtering

Common words that provide little search value can be filtered before indexing.

This reduces unnecessary entries in the index and focuses the search system on meaningful terms.

---

### 📄 11. Search Result Snippets

Search results include a small text snippet extracted from the matching document.

Example:

```text
Snippet:
... commonly used in cloud deployments.

Java applications can be deployed on cloud infrastructure.
...
```

This gives the user context about why a document matched the query.

---

# 🏗️ System Architecture

```text
                    ┌───────────────────┐
                    │     User Query    │
                    └─────────┬─────────┘
                              │
                              ▼
                    ┌───────────────────┐
                    │    Console UI     │
                    └─────────┬─────────┘
                              │
                              ▼
                    ┌───────────────────┐
                    │   Search Engine   │
                    └─────────┬─────────┘
                              │
              ┌───────────────┼───────────────┐
              │               │               │
              ▼               ▼               ▼
         Search Cache      Tokenizer      Suggestions
              │               │               │
              │               ▼               ▼
              │         Inverted Index      Trie
              │               │
              │               ▼
              │            Postings
              │               │
              │               ▼
              │        TF-IDF Ranking
              │               │
              └───────────────┤
                              ▼
                    ┌───────────────────┐
                    │  Search Results   │
                    └─────────┬─────────┘
                              │
               ┌──────────────┼──────────────┐
               ▼              ▼              ▼
          Spell Checker   Search History   Statistics
```

---

# 📂 Project Structure

```text
MiniGoogleSearchEngine/
│
├── .gitignore
├── pom.xml
├── README.md
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/
│   │   │   │
│   │   │   └── com/
│   │   │       │
│   │   │       └── searchengine/
│   │   │           │
│   │   │           ├── Main.java
│   │   │           │
│   │   │           ├── cache/
│   │   │           │   └── SearchCache.java
│   │   │           │
│   │   │           ├── engine/
│   │   │           │   └── SearchEngine.java
│   │   │           │
│   │   │           ├── history/
│   │   │           │   └── SearchHistory.java
│   │   │           │
│   │   │           ├── index/
│   │   │           │   └── InvertedIndex.java
│   │   │           │
│   │   │           ├── model/
│   │   │           │   ├── Document.java
│   │   │           │   ├── Posting.java
│   │   │           │   └── SearchResult.java
│   │   │           │
│   │   │           ├── parser/
│   │   │           │   ├── DocumentParser.java
│   │   │           │   ├── StopWords.java
│   │   │           │   └── Tokenizer.java
│   │   │           │
│   │   │           ├── ranking/
│   │   │           │   ├── RankingEngine.java
│   │   │           │   └── TFIDFCalculator.java
│   │   │           │
│   │   │           ├── spell/
│   │   │           │   └── SpellChecker.java
│   │   │           │
│   │   │           ├── statistics/
│   │   │           │   └── Statistics.java
│   │   │           │
│   │   │           ├── suggestion/
│   │   │           │   └── SuggestionEngine.java
│   │   │           │
│   │   │           ├── trie/
│   │   │           │   ├── Trie.java
│   │   │           │   └── TrieNode.java
│   │   │           │
│   │   │           ├── ui/
│   │   │           │   └── ConsoleUI.java
│   │   │           │
│   │   │           └── util/
│   │   │               ├── Constants.java
│   │   │               ├── FileLoader.java
│   │   │               └── TextUtils.java
│   │   │
│   │   └── resources/
│   │       │
│   │       └── documents/
│   │           ├── cloud.txt
│   │           ├── java.txt
│   │           └── python.txt
│   │
│   └── test/
│       └── java/
│
└── target/
    └── generated build files
```

---

# 🧩 Core Components

## `Main.java`

Application entry point.

Responsibilities:

- Create the search engine
- Load and index documents
- Start the console interface
- Handle application-level exceptions

---

## `SearchEngine.java`

Acts as the central coordinator of the entire application.

It connects:

- Document parser
- Tokenizer
- Inverted index
- Ranking engine
- Suggestion engine
- Spell checker
- Search cache
- Search history
- Statistics

The `SearchEngine` therefore acts as the main service layer of the project.

---

## `InvertedIndex.java`

Maintains the mapping:

```text
Word → Posting List
```

It provides operations for:

- Adding words
- Searching words
- Checking word existence
- Printing the index
- Clearing the index
- Getting index size

---

## `Posting.java`

Represents the occurrence of a word inside a document.

Stores:

```text
Document ID
Frequency
Positions
```

Example:

```text
Posting {
    documentId = 1
    frequency = 9
    positions = [2, 8, 14, ...]
}
```

---

## `Document.java`

Represents an indexed text document.

Contains document-level information such as:

- ID
- File name
- Content
- Word count
- File size
- Last modified information

---

## `SearchResult.java`

Represents the final ranked result returned to the user.

Contains:

- Matching document
- Relevance score
- Number of occurrences
- Result snippet

---

## `DocumentParser.java`

Responsible for reading text files and converting them into `Document` objects.

---

## `Tokenizer.java`

Converts document content and search queries into normalized tokens.

---

## `StopWords.java`

Contains common words that can be ignored during indexing and searching.

---

## `RankingEngine.java`

Responsible for ranking matching documents according to their calculated relevance scores.

Results are sorted in descending order of score.

---

## `TFIDFCalculator.java`

Handles the mathematical calculations required for TF-IDF ranking.

---

## `Trie.java` and `TrieNode.java`

Implement the Trie data structure used for prefix-based search suggestions.

---

## `SuggestionEngine.java`

Uses the Trie to generate suggestions for partially typed queries.

Example:

```text
jav → java
pyth → python
clou → cloud
```

---

## `SpellChecker.java`

Handles misspelled search queries and attempts to find the closest matching indexed word.

---

## `SearchCache.java`

Stores previously calculated search results and provides faster responses for repeated queries.

The cache uses an LRU-style access ordering mechanism with a maximum capacity.

---

## `SearchHistory.java`

Stores recent search queries and provides operations to:

- Add searches
- Retrieve history
- Check existing searches
- Get latest search
- Clear history

---

## `Statistics.java`

Tracks search performance and cache-related metrics.

---

## `ConsoleUI.java`

Provides the interactive command-line interface.

Users can:

- Enter search queries
- View results
- View suggestions
- Receive spelling corrections
- View search history
- View statistics
- Clear history
- Exit the application

---

## `Constants.java`

Stores application-wide configuration values such as:

- Application name
- Document directory
- Maximum suggestions
- Other configurable limits

---

## `FileLoader.java`

Provides utility functionality for loading files and reading document data.

---

## `TextUtils.java`

Contains reusable text-processing utility methods used throughout the application.

---

# 🔄 Search Workflow

When the user searches for a word such as:

```text
java
```

the following process occurs:

```text
User enters "java"
        ↓
ConsoleUI receives query
        ↓
SearchEngine normalizes query
        ↓
Tokenizer processes query
        ↓
SearchCache checks for previous result
        ↓
If cache miss:
        ↓
InvertedIndex searches for "java"
        ↓
Posting list is retrieved
        ↓
Matching documents are identified
        ↓
TF-IDF score is calculated
        ↓
RankingEngine sorts results
        ↓
Search snippet is generated
        ↓
Results stored in SearchCache
        ↓
Results returned to ConsoleUI
        ↓
Results displayed to user
```

---

# 🧪 Example Search

### Query

```text
java
```

### Result

```text
SEARCH RESULTS

1. java.txt
   Score       : 0.067578
   Occurrences : 9
   Word Count  : 54
   File Size   : 400 bytes

2. cloud.txt
   Score       : 0.006872
   Occurrences : 1
   Word Count  : 59
   File Size   : 454 bytes
```

The result ranking is based on the calculated TF-IDF score rather than simply returning documents in file order.

---

# ✏️ Spell Correction Example

### User Query

```text
jvaa
```

### Output

```text
Did you mean: java?
```

The correction is generated by comparing the query against the indexed vocabulary using edit distance.

---

# 🌳 Search Suggestion Example

### User Query

```text
jav
```

### Output

```text
Suggestions:
  - java
```

The Trie allows the system to efficiently locate words beginning with the specified prefix.

---

# ⚡ Cache Example

First search:

```text
Search: java
```

The search engine calculates and stores the result.

Repeated search:

```text
Search: java
```

The cached result can be returned without repeating the complete ranking process.

Example statistics:

```text
Total Searches : 2
Cache Hits     : 1
Cache Hit Rate : 50.00%
```

---

# 🖥️ Console Commands

| Command | Description |
|---|---|
| `/history` | Displays previous search queries |
| `/stats` | Displays search and cache statistics |
| `/clear` | Clears search history |
| `/exit` | Exits the application |

---

# 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Maven | Dependency and project management |
| HashMap | Fast word and cache lookups |
| ArrayList | Dynamic collections |
| Trie | Prefix-based suggestions |
| Inverted Index | Fast document retrieval |
| TF-IDF | Relevance ranking |
| Levenshtein Distance | Spell correction |
| File I/O | Document loading |
| OOP | Modular system architecture |

---

# 📐 Data Structures & Algorithms

This project demonstrates practical usage of several important DSA concepts:

- HashMap
- ArrayList
- LinkedHashMap
- Trie
- Lists
- Posting Lists
- Sorting
- String processing
- Levenshtein Distance
- TF-IDF calculation
- File traversal
- Search indexing

The project is designed to show how these concepts can be combined to build a functional search system.

---

# 🚀 Running the Project

## Requirements

- Java 17 or higher
- Maven
- IntelliJ IDEA or another Java IDE

## Clone the Repository

```bash
git clone https://github.com/shivanshsharmadev21/MiniGoogleSearchEngine.git
cd MiniGoogleSearchEngine
```

## Compile

```bash
mvn clean compile
```

## Run

Run:

```text
src/main/java/com/searchengine/Main.java
```

from IntelliJ IDEA or another Java IDE.

The application will automatically load the sample documents from:

```text
src/main/resources/documents/
```

---

# 📚 Sample Documents

The project currently includes sample documents covering:

- Java
- Cloud Computing
- Python

These documents are used to build the initial inverted index and demonstrate search, ranking, suggestions, and spell correction.

---

# 📈 Version History

## V1.0 — Basic Search Engine

The first version established the fundamental search functionality.

### Included

- Document loading
- Document parsing
- Text tokenization
- Stop-word filtering
- Inverted Index
- Posting lists
- Word frequency tracking
- Word position tracking
- Basic TF-IDF ranking
- Search result generation

Git commit:

```text
67caaf7
```

---

## V2.0 — Integrated Search Engine

V2.0 expanded the original search engine into a more complete search system.

### Added

- Search result caching
- Search history
- Trie-based suggestions
- Spell correction
- Levenshtein Distance
- Search snippets
- Search statistics
- Cache hit tracking
- Average search-time tracking
- Improved console UI
- Modular package architecture

Git commit:

```text
02e1778
```

---

# 🔖 Git Versions

```text
V1.0
↓
Basic Search Engine
↓
V2.0
↓
Integrated Search Engine
```

Available Git tags:

- `v1.0`
- `v2.0`

---

# 🔮 Future Improvements

The current architecture can be extended with more advanced search-engine capabilities.

Possible future improvements include:

- Multi-word query processing
- Phrase search
- Boolean queries
- BM25 ranking
- Query expansion
- Persistent index storage
- Concurrent document indexing
- REST API
- Web-based search interface
- Database-backed document storage
- Distributed indexing
- Distributed search
- Fuzzy search
- Advanced ranking signals

---

# 🎯 Learning Objectives

This project was built to gain practical understanding of:

- How search engines retrieve documents
- How inverted indexes improve search performance
- How TF-IDF measures document relevance
- How Trie structures support autocomplete
- How edit distance enables spell correction
- How caching improves repeated-query performance
- How modular OOP architecture can organize a larger Java application
- How different DSA concepts work together in a real-world system

---

# 👨‍💻 Author

**Shivansh Sharma**

B.Tech — Information Technology

This project was developed as a practical implementation of **Java, Data Structures & Algorithms, Information Retrieval, and Search Engine Architecture**.