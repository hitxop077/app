package vdb0zgj;

import java.util.ArrayList;
import java.util.Collections;
import nxhfvpq.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 extends MY3jR implements c70hupm.AAnYcst {
    public final N1vNRFSd.RFQ3AA8 cn2fu;
    public ArrayList qCP0O;
    public final N1vNRFSd supclA;

    public RFQ3AA8(N1vNRFSd n1vNRFSd, N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(n1vNRFSd);
        this.qCP0O = new ArrayList();
        this.supclA = n1vNRFSd;
        this.cn2fu = rfq3aa8;
    }

    public abstract JQAVH aNB31q();

    @Override // vdb0zgj.MY3jR, vdb0zgj.LNd998w, c70hupm.AAnYcst
    public abstract void apply();

    @Override // vdb0zgj.MY3jR, vdb0zgj.LNd998w
    public nxhfvpq.N1vNRFSd eszJ2B0a() {
        return aNB31q();
    }

    public RFQ3AA8 ydGaB1bU(Object... objArr) {
        Collections.addAll(this.qCP0O, objArr);
        return this;
    }
}
