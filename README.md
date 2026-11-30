# QA Banking Web Application — Manual Testing

Manual functional and non-functional testing project for the **QA Bank – Demo Banking Web Application**, covering end-to-end banking workflows, input validations, UI, security, and browser persistence.

---

## Project Details

- **Application:** QA Bank – Demo Banking Application.
- **Domain:** Web Application (Banking).
- **Testing Approach:** Black Box Manual Testing (Positive, Negative & Boundary-Value)
- **Environment:** Chrome / Edge (Windows / macOS / Android).
- **Prepared By:** Pratham Salian | **Reviewed By:** Manish Sir.
- **Test Artifact:** `QA Banking_Manual Testing'.

---

## Test Execution Summary

A total of **28 test scenarios** and **55 test cases** were executed across **6 primary test modules**

| Module | Total Cases | Passed | Failed | Blocked |
| :--- | :---: | :---: | :---: | :---: |
| **Registration** | 10 | 7 | 3 | 0 |
| **Login** | 8 | 8 | 0 | 0 |
| **Dashboard** *(incl. Transfer, Beneficiaries, History, Deposit/Withdraw, Profile)* | 21 | 13 | 8 | 0 |
| **UI** | 7 | 3 | 4 | 0 |
| **Security** | 4 | 2 | 2 | 0 |
| **Performance** | 5 | 5 | 0 | 0 |
| **Total** | **55** | **38 (69%)** | **17 (31%)** | **0 (0%)** |

---

## Key Defects Logged (`5 Total`)

- **Major / High (`4`):**
  - **Dashboard:** `Total Sent` and `Total Received` metrics remain at `0.00` instead of updating live.
  - **Fund Transfer:** Saved beneficiary / account type dropdown shows no selectable options.
  - **Beneficiaries:** Account number is not visible after adding, preventing beneficiary usage.
  - **Deposit / Withdraw:** Withdrawals succeed without password/security verification or expected restrictions.
- **Minor / Low (`1`):**
  - **Registration:** Form details persist after clicking Cancel.

---

## Conclusion

Out of **55** test cases executed, **38 passed (69%)** and **17 failed (31%)** due to validation, functional, and security issues. Core authentication and transaction history flows are stable, while high-severity defects in Beneficiaries, Fund Transfers, Dashboard metrics, and Deposit/Withdraw controls must be resolved and re-tested before release.
