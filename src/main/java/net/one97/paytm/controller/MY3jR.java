package net.one97.paytm.controller;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR {
    public static MY3jR dUI84;
    public ArrayList aXYSYCVY;
    public boolean eLbhX59K;
    public ArrayList eszJ2B0a;
    public ArrayList zDWsfFRp = new ArrayList();
    public ArrayList ivfTYNl = new ArrayList();
    public ConcurrentHashMap osx7Pl0E = new ConcurrentHashMap();

    public static MY3jR eLbhX59K() {
        if (dUI84 == null) {
            dUI84 = new MY3jR();
        }
        return dUI84;
    }

    public ArrayList aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public ArrayList dUI84() {
        return new ArrayList();
    }

    public void eszJ2B0a() {
        ArrayList arrayList = this.eszJ2B0a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.ivfTYNl;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    public ArrayList ivfTYNl() {
        return this.ivfTYNl;
    }

    public synchronized void mTWLV() {
        try {
            this.eszJ2B0a = new ArrayList();
            this.ivfTYNl = new ArrayList();
            ConcurrentHashMap concurrentHashMap = this.osx7Pl0E;
            if (concurrentHashMap != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    this.eszJ2B0a.add((String) entry.getKey());
                    this.ivfTYNl.add((Boolean) entry.getValue());
                }
            }
        } catch (Exception unused) {
        }
    }

    public boolean oZ7qYn() {
        return this.eLbhX59K;
    }

    public ArrayList osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public void q1ORKN(ArrayList arrayList) {
        this.aXYSYCVY = arrayList;
    }

    public void qLLw0g(String str, boolean z10, boolean z11) {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty(str) || this.osx7Pl0E.containsKey(str)) {
            return;
        }
        rjljd6i(this.osx7Pl0E.size(), str, Boolean.valueOf(z10), Boolean.valueOf(z11));
    }

    public final void rjljd6i(int i10, String str, Boolean bool, Boolean bool2) {
        if (i10 < 0 || i10 > this.osx7Pl0E.size()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i10 == 0) {
            linkedHashMap.put(str, bool);
            linkedHashMap.putAll(this.osx7Pl0E);
        } else {
            if (!bool2.booleanValue()) {
                linkedHashMap.put(str, bool);
            }
            if (this.osx7Pl0E.size() >= 3) {
                int i11 = 0;
                for (Map.Entry entry : this.osx7Pl0E.entrySet()) {
                    if (i11 < 2) {
                        linkedHashMap.put((String) entry.getKey(), (Boolean) entry.getValue());
                    }
                    i11++;
                }
            } else {
                linkedHashMap.putAll(this.osx7Pl0E);
            }
            if (bool2.booleanValue()) {
                linkedHashMap.put(str, bool);
            }
        }
        this.osx7Pl0E.clear();
        this.osx7Pl0E.putAll(linkedHashMap);
        linkedHashMap.clear();
    }

    public void uTIfLNK0(String str) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new ArrayList();
        }
        if (this.aXYSYCVY.contains(str)) {
            return;
        }
        if (this.aXYSYCVY.size() >= 3) {
            this.aXYSYCVY.remove(this.aXYSYCVY.size() - 1);
        }
        this.aXYSYCVY.add(0, str);
    }

    public void uYRSwDm(boolean z10) {
        this.eLbhX59K = z10;
    }

    public ArrayList zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public void zPJpxWz(ArrayList arrayList) {
        this.zDWsfFRp = arrayList;
    }

    public void yxejkub(ArrayList arrayList) {
    }
}
