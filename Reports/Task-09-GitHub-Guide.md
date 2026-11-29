# Task 9: GitHub Preparation Guide

**Student:** Husnain Salamat (`SE 251145`)  
**Suggested GitHub Repository Name:** `sqe-lab-se-251145` (matching `sqe-lab-<your-roll-number>`)

## What Has Already Been Done Locally

Inside `sqe-lab/`:
1. Created `.gitignore` containing `target/` so compiled Maven build files are not uploaded.
2. Initialized a local Git repository on branch `main`.
3. Staged `.gitignore`, `pom.xml`, `Calculator.java`, and `CalculatorTest.java`.
4. Created local commit `d8c0be1` with the commit message `"Lab 01"`.
5. **Nothing has been pushed to GitHub.**

## Optional: Fix Your Global Git Email Typo

Your current global Git config has a trailing `L` in `user.email` (`husnainsalamat924@gmail.comL`). If you want to fix it before pushing:

```zsh
git config --global user.email "husnainsalamat924@gmail.com"
```

## Steps to Push to GitHub (When You Are Ready)

1. Go to GitHub and create a new **empty** repository named `sqe-lab-se-251145` (**do not** initialize it with a README).
2. Open the Terminal inside `SQE-Lab/sqe-lab/` and run (replace `<your-username>` with your GitHub username):

```zsh
git remote add origin https://github.com/<your-username>/sqe-lab-se-251145.git
git push -u origin main
```

3. If you want to copy all commands from scratch (just like the lab manual), here is the Mac version of the full sequence:

```zsh
cd sqe-lab
git init
echo "target/" > .gitignore
git add .
git commit -m "Lab 01"
git branch -M main
git remote add origin https://github.com/<your-username>/sqe-lab-se-251145.git
git push -u origin main
```
