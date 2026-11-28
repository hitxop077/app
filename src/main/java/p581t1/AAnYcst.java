package p581t1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p551s1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final Map eszJ2B0a = new HashMap();

    public void aXYSYCVY(int i10) {
        Integer num = (Integer) this.eszJ2B0a.get(Integer.valueOf(i10));
        if (num == null) {
            num = 0;
        }
        this.eszJ2B0a.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
    }

    public int[] eszJ2B0a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > iIntValue) {
                iIntValue = ((Integer) entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (((Integer) entry.getValue()).intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return MY3jR.aXYSYCVY(arrayList);
    }
}
