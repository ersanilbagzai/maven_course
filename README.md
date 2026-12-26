# Apache Maven 3.10 for Beginners: course files

The code of the course, ready to build with JDK 21.

## Get the code of one lecture

Every lecture has a start tag and an end tag. Lecture 7.1 has `s07-01-start` and `s07-01-end`.

```bash
git clone https://github.com/ersanilbagzai/maven_course.git
cd maven_course
git checkout s07-01-start
```

`git checkout main` brings you back to the finished project.

## Folders on main

| Folder | What it is | Section |
|---|---|---|
| `byhand` | three Java files, compiled without Maven | 1 |
| `install` | a script that runs the four install checks (macOS, Linux; `.cmd` for Windows) | 2 |
| `minimal` | the smallest POM | 6 |
| `project1-code`, `project1` | the first project: given classes and solution | 9 |
| `deps-lab` | small libraries to practise version conflicts | 10 |
| `section11-code` to `section20-code` | files that a lecture hands out | 11 to 20 |
| `tasktrack-parent` | TaskTrack, the finished multi-module project | 13 to 21 |
| `bonus-gradle` | the same project with Gradle | bonus |
| `handouts` | cheat sheet and interview map as PDF | 9, 21 |

Lecture 3.1 creates TaskTrack in the folder `tasktrack`. Lecture 13.1 moves it into `tasktrack-parent`.

Build the finished project:

```bash
cd tasktrack-parent
./mvnw clean verify
```
