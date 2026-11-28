package p489q;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NUIvmoc extends O5Z56VT6 {
    private final List<RFQ3AA8> componentsInCycle;

    public NUIvmoc(List<RFQ3AA8> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<RFQ3AA8> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
