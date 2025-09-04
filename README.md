# 🧾 Invoice Processor (Dirty Version)

This is the **dirty starting point** for the Invoice Processor kata.  
Your task: **refactor** this messy codebase before adding new features.

---

## Story
Marketing has requested support for a new **“Gold Partner”** customer type with its own discount rules.

---

## Risk
The current calculator uses:
- Cryptic integer codes (1=regular, 2=vip, …)
- Magic numbers scattered everywhere for discounts, shipping, and tax
- Duplicated logic between `InvoiceCalculator` and `PromotionEngine`
- Mixed concerns: calculation, formatting, and locale handling in one method

Adding new customer types or pricing rules will make the system unmanageable.

---

## Refactoring Goal
Introduce clear domain concepts and remove duplication:
- Replace integer codes with an enum `CustomerType`
- Replace magic numbers with named constants
- Extract discount, shipping, and tax logic into focused methods
- Ensure formatting and locale handling are separate from calculation

---

## Steps
1. Write tests to pin down existing behavior.  
2. Introduce a `CustomerType` enum.  
3. Move discount logic into a dedicated method/service.  
4. Extract shipping fee and tax into clear methods.  
5. Remove duplication between `InvoiceCalculator` and `PromotionEngine`.  
6. After cleaning, add the **“Gold Partner”** type cleanly.  

---

Happy refactoring 🚀
