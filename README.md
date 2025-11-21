# Hival Coding Test – Polynomial Constant Term Calculator

This project computes the constant term **C** of a monic polynomial by reading root values from a JSON file.  
Each root is provided in a specific number base, and the program converts all values to base 10 using **BigInteger** to handle extremely large inputs.

---

## 📌 Features
- Reads structured input from `input.json`
- Converts numbers from any base (2–16)
- Supports arbitrarily large values using `BigInteger`
- Computes constant term of a polynomial of degree **k − 1**, where **k** is provided in the JSON
- Works for both sample and evaluation test cases

---

## 📁 Project Structure
Hival-Coding-Test/
├── Main.java
├── input.json
├── lib/
│ └── gson-2.10.1.jar
├── README.md


---

## ⚙️ How It Works

1. Reads `n` total roots and `k` required roots from `keys`.
2. Extracts the first **k** root objects.
3. Converts each value from its base → base 10 using `BigInteger`.
4. Builds the constant term of a monic polynomial:

\[
C = (-1)^k \times (r_1 \times r_2 \times ... \times r_k)
\]

5. Prints `C` as the final output.

---


## 🧪 Sample Output (Test Case 2)

C = -68251311922474227931291131263381395876233236117406283186409459444825993094514406289867143593522348021427278506790766073198900


---

## 🛠 Requirements
- Java JDK 17+ (recommended JDK 21)
- Gson Library (already included in `lib/`)

---

## ✍️ Author
Vinay Kumar





