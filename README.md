# CreatorFlow — Creator Deal Prioritizer & Search Engine

Built for Apuroop's **OVO Talent Engineering Internship** 2-minute demo.  
Zero install, zero build step, zero backend — runs in any browser directly from `index.html`.

## What It Demonstrates

| Data Structure | Java Reference | Time Complexity | Feature in CreatorFlow |
| :--- | :--- | :--- | :--- |
| **Max-Heap Priority Queue** | `java/DealPriorityQueue.java` | `O(log n)` insert/poll, `O(1)` peek | Ranks active creator deals by `Value × Urgency × Stage` and powers the **Top Deal Next** spotlight |
| **Prefix Trie** | `java/CreatorSearchTrie.java` | `O(m)` prefix walk | Instant autocomplete across creator names, brands, handles, IDs, and tags with live node-visit vs linear scan comparison |
| **LIFO Undo Stack** | `java/ActionHistoryStack.java` | `O(1)` push/pop | Reverts any add, stage advance, status change, delete, or reset (`Ctrl/Cmd+Z` or **Undo** button) |
| **HashMap Index** | `java/DealMapIndex.java` | `O(1)` lookup | Instant lookup by Deal ID (`DL-101`, etc.) and live stage-filter counts |

## 3-Step GitHub Pages Deploy (Free Live Link)

1. Create a new **public** GitHub repository (e.g., `creatorflow-ovo-demo`) and upload `index.html` (plus `README.md` and `java/` if you want reviewers to browse the Java classes).
2. In the repo, go to **Settings → Pages → Build and deployment**, choose **Deploy from a branch**, select **`main`** and folder **`/ (root)`**, and click **Save**.
3. Wait ~60 seconds, then refresh **Settings → Pages** to copy your live URL (`https://<your-username>.github.io/creatorflow-ovo-demo/`) and paste it into the OVO Talent form!

## Run Locally in 1 Click

Double-click `index.html` in Finder/File Explorer — it opens directly in your browser with full offline support.
