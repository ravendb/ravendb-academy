# RavenDB Academy 

Hey there! Welcome to **RavenDB Academy**! 

This is where you'll find the materials for our RavenDB video courses: sample code, exercises, solutions, and everything that helps you learn step by step. We're glad you're here! 


## Modules

| Module | Topic |
|--------|-------|
| [M01](M01-Getting-Started) | Getting Started |


## Getting the files

Clone the whole academy:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

### Just one lesson

Don't want the whole academy? Use a sparse clone to download only the lesson you're working on (requires Git 2.25 or newer). Replace the folder name in the last command with the lesson you want, for example `M01-Getting-Started/L12-Your-First-App-Python`:

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L12-Your-First-App-Python
```

Each lesson's README also has the exact command for that lesson.

Happy learning! 💙
