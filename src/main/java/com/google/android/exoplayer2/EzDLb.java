package com.google.android.exoplayer2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EzDLb extends MY3jR {
    public final HashMap ca3iT;
    public final int[] dNE3s;
    public final int fdmP9GD;
    public final FgkUs1[] i2VlO;
    public final int[] pz7TsV;
    public final int vskcqLTQ;
    public final Object[] zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzDLb(Collection collection, muq3905x.ECK8f eCK8f) {
        super(false, eCK8f);
        int iOyaOvpOs = 0;
        int size = collection.size();
        this.pz7TsV = new int[size];
        this.dNE3s = new int[size];
        this.i2VlO = new FgkUs1[size];
        this.zigsCJW = new Object[size];
        this.ca3iT = new HashMap();
        Iterator it2 = collection.iterator();
        int iUTIfLNK0 = 0;
        int i10 = 0;
        while (it2.hasNext()) {
            CadWAic cadWAic = (CadWAic) it2.next();
            this.i2VlO[i10] = cadWAic.aXYSYCVY();
            this.dNE3s[i10] = iOyaOvpOs;
            this.pz7TsV[i10] = iUTIfLNK0;
            iOyaOvpOs += this.i2VlO[i10].oyaOvpOs();
            iUTIfLNK0 += this.i2VlO[i10].uTIfLNK0();
            this.zigsCJW[i10] = cadWAic.eszJ2B0a();
            this.ca3iT.put(this.zigsCJW[i10], Integer.valueOf(i10));
            i10++;
        }
        this.fdmP9GD = iOyaOvpOs;
        this.vskcqLTQ = iUTIfLNK0;
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public FgkUs1 d3penA(int i10) {
        return this.i2VlO[i10];
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public int eImdmIyv(Object obj) {
        Integer num = (Integer) this.ca3iT.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public int eTQUrp(int i10) {
        return t3jmd7k.YcaGN.oZ7qYn(this.dNE3s, i10 + 1, false, false);
    }

    public List f4bPf() {
        return Arrays.asList(this.i2VlO);
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public int fk0tr(int i10) {
        return this.pz7TsV[i10];
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public Object jdF33N(int i10) {
        return this.zigsCJW[i10];
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public int mK94T(int i10) {
        return t3jmd7k.YcaGN.oZ7qYn(this.pz7TsV, i10 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int oyaOvpOs() {
        return this.fdmP9GD;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int uTIfLNK0() {
        return this.vskcqLTQ;
    }

    @Override // com.google.android.exoplayer2.MY3jR
    public int z3luKc(int i10) {
        return this.dNE3s[i10];
    }
}
