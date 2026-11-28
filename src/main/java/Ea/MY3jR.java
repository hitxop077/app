package Ea;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UShort;
import p269io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends p269io.netty.util.AAnYcst implements SFMiYa {
    public Object bBHqyf;
    public Object ca3iT;
    public byte dNE3s;
    public short fdmP9GD;
    public Object i2VlO;
    public boolean pz7TsV;
    public VI3TfJlk vskcqLTQ;
    public final p269io.netty.util.LksRT6 xINpNt2d;
    public Object zigsCJW;
    public static final p269io.netty.util.Jg4Z0Io9 xnFvJEz = p269io.netty.util.XR9Xco.aXYSYCVY().eLbhX59K(SFMiYa.class);
    public static final int cOkM2 = GMtmhHQ.QUESTION.ordinal();

    public MY3jR(int i10) {
        this(i10, VI3TfJlk.zYD7SXW6);
    }

    public static int bsO5Vo(GMtmhHQ gMtmhHQ) {
        return ((GMtmhHQ) p269io.netty.util.internal.VVpVRy.eLbhX59K(gMtmhHQ, "section")).ordinal();
    }

    public static ArrayList mTWLV() {
        return new ArrayList(2);
    }

    public static H8UuVVi oZ7qYn(Object obj) {
        return (H8UuVVi) obj;
    }

    public static H8UuVVi rjljd6i(int i10, H8UuVVi h8UuVVi) {
        if (i10 != cOkM2 || (p269io.netty.util.internal.VVpVRy.eLbhX59K(h8UuVVi, "record") instanceof Jg4Z0Io9)) {
            return h8UuVVi;
        }
        throw new IllegalArgumentException("record: " + h8UuVVi + " (expected: " + p269io.netty.util.internal.H8UuVVi.oZ7qYn(Jg4Z0Io9.class) + ')');
    }

    @Override // Ea.SFMiYa
    public H8UuVVi aNB31q(GMtmhHQ gMtmhHQ) {
        return rJCQt16(bsO5Vo(gMtmhHQ));
    }

    @Override // Ea.SFMiYa
    public boolean ceTXybVl() {
        return this.pz7TsV;
    }

    @Override // p269io.netty.util.AAnYcst
    public void eLbhX59K() {
        zPJpxWz();
        p269io.netty.util.LksRT6 lksRT6 = this.xINpNt2d;
        if (lksRT6 != null) {
            lksRT6.aXYSYCVY(this);
        }
    }

    public SFMiYa eTQUrp(boolean z10) {
        this.pz7TsV = z10;
        return this;
    }

    @Override // Ea.SFMiYa
    public H8UuVVi egsKh(GMtmhHQ gMtmhHQ, int i10) {
        return jAM6dcNA(bsO5Vo(gMtmhHQ), i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        if (id() != sFMiYa.id()) {
            return false;
        }
        if (this instanceof AXWzg4r) {
            if (!(sFMiYa instanceof AXWzg4r)) {
                return false;
            }
        } else if (sFMiYa instanceof AXWzg4r) {
            return false;
        }
        return true;
    }

    public SFMiYa f4bPf(Object obj) {
        p269io.netty.util.LksRT6 lksRT6 = this.xINpNt2d;
        if (lksRT6 != null) {
            lksRT6.eszJ2B0a(obj);
        }
        return this;
    }

    @Override // Ea.SFMiYa
    public int fIz14cTt(GMtmhHQ gMtmhHQ) {
        return uYRSwDm(bsO5Vo(gMtmhHQ));
    }

    public SFMiYa gA0EO(int i10) {
        this.dNE3s = (byte) (i10 & 7);
        return this;
    }

    public int hashCode() {
        return (id() * 31) + (!(this instanceof AXWzg4r) ? 1 : 0);
    }

    @Override // Ea.SFMiYa
    public int id() {
        return this.fdmP9GD & UShort.MAX_VALUE;
    }

    public SFMiYa ivfTYNl(GMtmhHQ gMtmhHQ, H8UuVVi h8UuVVi) {
        osx7Pl0E(bsO5Vo(gMtmhHQ), h8UuVVi);
        return this;
    }

    public final H8UuVVi jAM6dcNA(int i10, int i11) {
        Object objN84TFkA9 = n84TFkA9(i10);
        if (objN84TFkA9 == null) {
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: none)");
        }
        if (!(objN84TFkA9 instanceof H8UuVVi)) {
            return oZ7qYn(((List) objN84TFkA9).get(i11));
        }
        if (i11 == 0) {
            return oZ7qYn(objN84TFkA9);
        }
        throw new IndexOutOfBoundsException("index: " + i11 + "' (expected: 0)");
    }

    public final void jdF33N(int i10, Object obj) {
        if (i10 == 0) {
            this.i2VlO = obj;
            return;
        }
        if (i10 == 1) {
            this.zigsCJW = obj;
        } else if (i10 == 2) {
            this.ca3iT = obj;
        } else {
            if (i10 != 3) {
                throw new Error();
            }
            this.bBHqyf = obj;
        }
    }

    public SFMiYa mK94T(VI3TfJlk vI3TfJlk) {
        this.vskcqLTQ = (VI3TfJlk) p269io.netty.util.internal.VVpVRy.eLbhX59K(vI3TfJlk, "opCode");
        return this;
    }

    public final Object n84TFkA9(int i10) {
        if (i10 == 0) {
            return this.i2VlO;
        }
        if (i10 == 1) {
            return this.zigsCJW;
        }
        if (i10 == 2) {
            return this.ca3iT;
        }
        if (i10 == 3) {
            return this.bBHqyf;
        }
        throw new Error();
    }

    public final void osx7Pl0E(int i10, H8UuVVi h8UuVVi) {
        rjljd6i(i10, h8UuVVi);
        Object objN84TFkA9 = n84TFkA9(i10);
        if (objN84TFkA9 == null) {
            jdF33N(i10, h8UuVVi);
            return;
        }
        if (!(objN84TFkA9 instanceof H8UuVVi)) {
            ((List) objN84TFkA9).add(h8UuVVi);
            return;
        }
        ArrayList arrayListMTWLV = mTWLV();
        arrayListMTWLV.add(oZ7qYn(objN84TFkA9));
        arrayListMTWLV.add(h8UuVVi);
        jdF33N(i10, arrayListMTWLV);
    }

    public SFMiYa oyaOvpOs(int i10) {
        return (SFMiYa) super.retain(i10);
    }

    @Override // Ea.SFMiYa
    public int qLLw0g() {
        return this.dNE3s;
    }

    public final H8UuVVi rJCQt16(int i10) {
        Object objN84TFkA9 = n84TFkA9(i10);
        if (objN84TFkA9 == null) {
            return null;
        }
        if (objN84TFkA9 instanceof H8UuVVi) {
            return oZ7qYn(objN84TFkA9);
        }
        List list = (List) objN84TFkA9;
        if (list.isEmpty()) {
            return null;
        }
        return oZ7qYn(list.get(0));
    }

    public SFMiYa rtsRj() {
        return (SFMiYa) super.retain();
    }

    public SFMiYa sMxPLer(int i10) {
        this.fdmP9GD = (short) i10;
        return this;
    }

    public final void uTIfLNK0(int i10) {
        Object objN84TFkA9 = n84TFkA9(i10);
        jdF33N(i10, null);
        if (objN84TFkA9 instanceof p269io.netty.util.JmXmcSi) {
            ((p269io.netty.util.JmXmcSi) objN84TFkA9).release();
            return;
        }
        if (objN84TFkA9 instanceof List) {
            List list = (List) objN84TFkA9;
            if (list.isEmpty()) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ReferenceCountUtil.release(it2.next());
            }
        }
    }

    public final int uYRSwDm(int i10) {
        Object objN84TFkA9 = n84TFkA9(i10);
        if (objN84TFkA9 == null) {
            return 0;
        }
        if (objN84TFkA9 instanceof H8UuVVi) {
            return 1;
        }
        return ((List) objN84TFkA9).size();
    }

    @Override // Ea.SFMiYa
    public VI3TfJlk wtGiK9b() {
        return this.vskcqLTQ;
    }

    public SFMiYa z3luKc() {
        return (SFMiYa) super.touch();
    }

    public SFMiYa zPJpxWz() {
        for (int i10 = 0; i10 < 4; i10++) {
            uTIfLNK0(i10);
        }
        return this;
    }

    public MY3jR(int i10, VI3TfJlk vI3TfJlk) {
        this.xINpNt2d = xnFvJEz.uTIfLNK0(this);
        sMxPLer(i10);
        mK94T(vI3TfJlk);
    }
}
