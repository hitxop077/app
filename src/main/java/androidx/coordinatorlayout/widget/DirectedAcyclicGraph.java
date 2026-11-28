package androidx.coordinatorlayout.widget;

import androidx.collection.ZQB7k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import wodoxfe.W7Cnq5;
import wodoxfe.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {
    private final XbU7b mListPool = new W7Cnq5(10);
    private final ZQB7k mGraph = new ZQB7k();
    private final ArrayList<T> mSortResult = new ArrayList<>();
    private final HashSet<T> mSortTmpMarked = new HashSet<>();

    /* JADX WARN: Multi-variable type inference failed */
    private void dfs(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t10)) {
            return;
        }
        if (hashSet.contains(t10)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t10);
        ArrayList arrayList2 = (ArrayList) this.mGraph.get(t10);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                dfs(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t10);
        arrayList.add(t10);
    }

    private ArrayList<T> getEmptyList() {
        ArrayList<T> arrayList = (ArrayList) this.mListPool.acquire();
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    private void poolList(ArrayList<T> arrayList) {
        arrayList.clear();
        this.mListPool.eszJ2B0a(arrayList);
    }

    public void addEdge(T t10, T t11) {
        if (!this.mGraph.containsKey(t10) || !this.mGraph.containsKey(t11)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> emptyList = (ArrayList) this.mGraph.get(t10);
        if (emptyList == null) {
            emptyList = getEmptyList();
            this.mGraph.put(t10, emptyList);
        }
        emptyList.add(t11);
    }

    public void addNode(T t10) {
        if (this.mGraph.containsKey(t10)) {
            return;
        }
        this.mGraph.put(t10, null);
    }

    public void clear() {
        int size = this.mGraph.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayList = (ArrayList) this.mGraph.uYRSwDm(i10);
            if (arrayList != null) {
                poolList(arrayList);
            }
        }
        this.mGraph.clear();
    }

    public boolean contains(T t10) {
        return this.mGraph.containsKey(t10);
    }

    public List getIncomingEdges(T t10) {
        return (List) this.mGraph.get(t10);
    }

    public List<T> getOutgoingEdges(T t10) {
        int size = this.mGraph.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.mGraph.uYRSwDm(i10);
            if (arrayList2 != null && arrayList2.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.mGraph.zPJpxWz(i10));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList<T> getSortedList() {
        this.mSortResult.clear();
        this.mSortTmpMarked.clear();
        int size = this.mGraph.size();
        for (int i10 = 0; i10 < size; i10++) {
            dfs(this.mGraph.zPJpxWz(i10), this.mSortResult, this.mSortTmpMarked);
        }
        return this.mSortResult;
    }

    public boolean hasOutgoingEdges(T t10) {
        int size = this.mGraph.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.mGraph.uYRSwDm(i10);
            if (arrayList != null && arrayList.contains(t10)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.mGraph.size();
    }
}
