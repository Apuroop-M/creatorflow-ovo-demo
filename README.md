# CreatorFlow — Creator Deal Prioritizer & Search Engine

**[Live Demo — Launch Interactive App](https://apuroop-m.github.io/creatorflow-ovo-demo/)** | [Source Code](https://github.com/Apuroop-M/creatorflow-ovo-demo)

Eliminates manual triage of inbound creator sponsorship deals by ranking opportunities with a live Max-Heap, accelerating lookups via a Prefix Trie and HashMap, and supporting instant LIFO undo.
Built with **Java** (core data structures), **HTML/CSS/JavaScript** (zero-backend browser visualizer), and **GitHub Pages**.

### Source Structure (1-Click Jump)
- [`index.html`](./index.html) — Self-contained interactive visualizer (binary heap tree, deal queue, prefix search, undo, Java source viewer)
- [`DealPriorityQueue.java`](./DealPriorityQueue.java) — Max-Heap priority queue (`O(log n)` insert/poll, `O(1)` peek)
- [`CreatorSearchTrie.java`](./CreatorSearchTrie.java) — Prefix Trie for instant creator/brand search (`O(m)` prefix walk)
- [`ActionHistoryStack.java`](./ActionHistoryStack.java) — LIFO undo stack for state rollback (`O(1)` push/pop)
- [`DealMapIndex.java`](./DealMapIndex.java) — HashMap index for direct deal lookups (`O(1)` average)
- [`CreatorDeal.java`](./CreatorDeal.java) — Core deal model & priority scoring

### Run Locally
Open [`index.html`](./index.html) directly in any browser—no build step, install, or backend required.
