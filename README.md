

# 🧩 LeetCode 142 - Linked List Cycle II

## 📘 Problem Statement

Given the `head` of a linked list, return the **node where the cycle begins**. If there is **no cycle**, return `null`.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer.

**Do not modify the linked list.**

---

## 📝 Example

### Example 1:
```

Input: head = \[3,2,0,-4], pos = 1
Output: Node at index 1
Explanation: There is a cycle, and the node with value 2 is the start.

```

### Example 2:
```

Input: head = \[1,2], pos = 0
Output: Node at index 0
Explanation: Cycle starts at the head node.

```

### Example 3:
```

Input: head = \[1], pos = -1
Output: null
Explanation: No cycle.

````

---

## 🔍 Constraints

- The number of nodes in the list is in the range `[0, 10^4]`.
- `-10^5 <= Node.val <= 10^5`
- `pos` is `-1` if there is no cycle. Otherwise, it’s the index of the node where the tail connects.

---

---

## 🔁 BruteForce Approach (Using HashSet)
> ⚠️ Uses **O(n)** space.

---


## 🚀 Optimized Approach

### ✅ Floyd’s Cycle Detection + Cycle Start Logic
- Use two pointers (`slow` and `fast`) to **detect a cycle**.
- Once a cycle is detected (`slow == fast`), reset one pointer to the `head`.
- Move both pointers one step at a time — the node where they meet is the **start of the cycle**.

---

## 🧠 Complexity Analysis

* **Time Complexity:** `O(n)` – In the worst case, we traverse the list twice.
* **Space Complexity:** `O(1)` – No extra memory used.


## 🧩 Intuition Behind Floyd's Algorithm

Let:

* `a` = distance from head to cycle start.
* `b` = distance from cycle start to meeting point.
* `c` = length of the remaining cycle.

Floyd’s cycle detection guarantees:

* After detection, setting one pointer to `head` and moving both one step at a time will meet at the **cycle's start node**.

---

## 🔗 LeetCode Link

[LeetCode Problem 142 – Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)

---
