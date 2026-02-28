# A4 DIY Calculator

Your readme should include the following information. Each student needs to submit their own reflection, even when pair programming.  Please write N/A if an item does not apply.

## Basic Information

Your Name: Zhou Jingyuan

Other collaborators you worked with, including TAs (and feel free to give a shoutout to anyone who was particularly helpful):

Any references used besides JavaDoc and course materials:
# I used AI for helping to figure out compile error in Gradescope after I successfully compiled in the terminal. I found that for the Gradescope Queue ADT is different from what we have provided, there is no enqueue() and dequeue(), so I have to change my code.

## Questions for You

Which backing structure did you choose for your Stack/Queue (SLL or DynamicArray), and why? 
# I used SLL for my Stack and Queue implementations.A stac can use addFirst() and removeFirst() for push and operation with O(1) time complexity, while the queue can also use to maintain FIFO behavior with O(1) time complexity.

What is the runtime cost of each primary operation (push/pop/peek for Stack; enqueue/dequeue/peek for Queue) with your choice?
# Stack: push/pop/peek --> O(1)
# Queue: enqueue/dequeue/peek--> O(n)

## Reflection

Reflection on your experience with this assignment:
# SLL provides efficient O(n) time-complexity operation, including insertions and removals at the ends, making it well-suited for stack and queue operations, while SLL lacks efficient random access.
