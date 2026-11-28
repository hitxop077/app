package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.Wg91SLQ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn implements RkdvoZ, androidx.compose.ui.layout.QLaNltKD {
    public final JmXmcSi gmzPK;
    public final O5Z56VT6 njNibPNp;
    public final Wg91SLQ vo5p9AUA;
    public final HashMap zYD7SXW6 = new HashMap();

    public IMpOqqn(O5Z56VT6 o5z56vt6, Wg91SLQ wg91SLQ) {
        this.njNibPNp = o5z56vt6;
        this.vo5p9AUA = wg91SLQ;
        this.gmzPK = (JmXmcSi) o5z56vt6.zDWsfFRp().invoke();
    }

    @Override // fxz8mb.Bv3FS
    public float aNB31q(long j10) {
        return this.vo5p9AUA.aNB31q(j10);
    }

    @Override // fxz8mb.LNd998w
    public int e0iijGfH(float f10) {
        return this.vo5p9AUA.e0iijGfH(f10);
    }

    @Override // fxz8mb.Bv3FS
    public long elpzZmY(float f10) {
        return this.vo5p9AUA.elpzZmY(f10);
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.vo5p9AUA.getDensity();
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return this.vo5p9AUA.getLayoutDirection();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.vo5p9AUA.hdY4U1I();
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public androidx.compose.ui.layout.O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        return this.vo5p9AUA.i8UtiT(i10, i11, map, function1, function2);
    }

    @Override // androidx.compose.foundation.lazy.layout.RkdvoZ, fxz8mb.LNd998w
    public float n84TFkA9(int i10) {
        return this.vo5p9AUA.n84TFkA9(i10);
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public boolean nCkWf() {
        return this.vo5p9AUA.nCkWf();
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public androidx.compose.ui.layout.O0DWnU qTUhfZ(int i10, int i11, Map map, Function1 function1) {
        return this.vo5p9AUA.qTUhfZ(i10, i11, map, function1);
    }

    @Override // fxz8mb.LNd998w
    public float r1Qlf(long j10) {
        return this.vo5p9AUA.r1Qlf(j10);
    }

    @Override // fxz8mb.LNd998w
    public long r5PETn(long j10) {
        return this.vo5p9AUA.r5PETn(j10);
    }

    @Override // fxz8mb.LNd998w
    public long rrOpSI(float f10) {
        return this.vo5p9AUA.rrOpSI(f10);
    }

    @Override // fxz8mb.LNd998w
    public long sgXstV(long j10) {
        return this.vo5p9AUA.sgXstV(j10);
    }

    @Override // fxz8mb.LNd998w
    public float u4hrVG5i(float f10) {
        return this.vo5p9AUA.u4hrVG5i(f10);
    }

    @Override // fxz8mb.LNd998w
    public int vY04b(long j10) {
        return this.vo5p9AUA.vY04b(j10);
    }

    @Override // fxz8mb.LNd998w
    public float wsnPLH(float f10) {
        return this.vo5p9AUA.wsnPLH(f10);
    }

    @Override // androidx.compose.foundation.lazy.layout.RkdvoZ
    public List yiLiUsMh(int i10, long j10) {
        List list = (List) this.zYD7SXW6.get(Integer.valueOf(i10));
        if (list != null) {
            return list;
        }
        Object key = this.gmzPK.getKey(i10);
        List listTV9jQB5 = this.vo5p9AUA.tV9jQB5(key, this.njNibPNp.aXYSYCVY(i10, key, this.gmzPK.getContentType(i10)));
        int size = listTV9jQB5.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((androidx.compose.ui.layout.QChIE25g) listTV9jQB5.get(i11)).pIeOLUO0(j10));
        }
        this.zYD7SXW6.put(Integer.valueOf(i10), arrayList);
        return arrayList;
    }
}
