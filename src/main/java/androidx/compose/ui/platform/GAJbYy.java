package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GAJbYy {
    public static final fu36n3.HicDZW eszJ2B0a = new fu36n3.HicDZW(0.0f, 0.0f, 10.0f, 10.0f);

    public static final androidx.collection.U080F aXYSYCVY(androidx.compose.ui.semantics.VI3TfJlk vI3TfJlk) {
        androidx.compose.ui.semantics.SFMiYa sFMiYaEszJ2B0a = vI3TfJlk.eszJ2B0a();
        androidx.collection.AliKj1I aliKj1IAXYSYCVY = androidx.collection.VI3TfJlk.aXYSYCVY();
        if (sFMiYaEszJ2B0a.rJCQt16().bsO5Vo() && sFMiYaEszJ2B0a.rJCQt16().oyaOvpOs()) {
            fu36n3.HicDZW hicDZWRjljd6i = sFMiYaEszJ2B0a.rjljd6i();
            eLbhX59K(new Region(Math.round(hicDZWRjljd6i.rjljd6i()), Math.round(hicDZWRjljd6i.q1ORKN()), Math.round(hicDZWRjljd6i.zPJpxWz()), Math.round(hicDZWRjljd6i.ivfTYNl())), sFMiYaEszJ2B0a, aliKj1IAXYSYCVY, sFMiYaEszJ2B0a, new Region());
        }
        return aliKj1IAXYSYCVY;
    }

    public static final View dUI84(AndroidViewsHandler androidViewsHandler, int i10) {
        Object next;
        Iterator<T> it2 = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((androidx.compose.ui.node.EY5bX) ((Map.Entry) next).getKey()).zgyCN88q() != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    public static final void eLbhX59K(Region region, androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.collection.AliKj1I aliKj1I, androidx.compose.ui.semantics.SFMiYa sFMiYa2, Region region2) {
        androidx.compose.ui.layout.IMpOqqn iMpOqqnMTWLV;
        boolean z10 = (sFMiYa2.rJCQt16().bsO5Vo() && sFMiYa2.rJCQt16().oyaOvpOs()) ? false : true;
        if (!region.isEmpty() || sFMiYa2.yxejkub() == sFMiYa.yxejkub()) {
            if (!z10 || sFMiYa2.c1pvtY()) {
                fu36n3.HicDZW hicDZWBsO5Vo = sFMiYa2.bsO5Vo();
                int iRound = Math.round(hicDZWBsO5Vo.rjljd6i());
                int iRound2 = Math.round(hicDZWBsO5Vo.q1ORKN());
                int iRound3 = Math.round(hicDZWBsO5Vo.zPJpxWz());
                int iRound4 = Math.round(hicDZWBsO5Vo.ivfTYNl());
                region2.set(iRound, iRound2, iRound3, iRound4);
                int iYxejkub = sFMiYa2.yxejkub() == sFMiYa.yxejkub() ? -1 : sFMiYa2.yxejkub();
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (sFMiYa2.c1pvtY()) {
                        androidx.compose.ui.semantics.SFMiYa sFMiYaJAM6dcNA = sFMiYa2.jAM6dcNA();
                        fu36n3.HicDZW hicDZWRjljd6i = (sFMiYaJAM6dcNA == null || (iMpOqqnMTWLV = sFMiYaJAM6dcNA.mTWLV()) == null || !iMpOqqnMTWLV.bsO5Vo()) ? eszJ2B0a : sFMiYaJAM6dcNA.rjljd6i();
                        aliKj1I.oyaOvpOs(iYxejkub, new LV4CzgpJ(sFMiYa2, new Rect(Math.round(hicDZWRjljd6i.rjljd6i()), Math.round(hicDZWRjljd6i.q1ORKN()), Math.round(hicDZWRjljd6i.zPJpxWz()), Math.round(hicDZWRjljd6i.ivfTYNl()))));
                        return;
                    } else {
                        if (iYxejkub == -1) {
                            aliKj1I.oyaOvpOs(iYxejkub, new LV4CzgpJ(sFMiYa2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                aliKj1I.oyaOvpOs(iYxejkub, new LV4CzgpJ(sFMiYa2, region2.getBounds()));
                List listOyaOvpOs = sFMiYa2.oyaOvpOs();
                for (int size = listOyaOvpOs.size() - 1; -1 < size; size--) {
                    eLbhX59K(region, sFMiYa, aliKj1I, (androidx.compose.ui.semantics.SFMiYa) listOyaOvpOs.get(size), region2);
                }
                if (osx7Pl0E(sFMiYa2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final I8loLBkM eszJ2B0a(List list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((I8loLBkM) list.get(i11)).zDWsfFRp() == i10) {
                return (I8loLBkM) list.get(i11);
            }
        }
        return null;
    }

    public static final androidx.compose.ui.text.QLaNltKD ivfTYNl(androidx.compose.ui.semantics.JQAVH jqavh) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.MY3jR mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavh, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.rjljd6i());
        if (mY3jR == null || (function1 = (Function1) mY3jR.eszJ2B0a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (androidx.compose.ui.text.QLaNltKD) arrayList.get(0);
    }

    public static final String oZ7qYn(int i10) {
        androidx.compose.ui.semantics.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY;
        if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(i10, mY3jR.eszJ2B0a())) {
            return "android.widget.Button";
        }
        if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(i10, mY3jR.aXYSYCVY())) {
            return "android.widget.CheckBox";
        }
        if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(i10, mY3jR.ivfTYNl())) {
            return "android.widget.RadioButton";
        }
        if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(i10, mY3jR.zDWsfFRp())) {
            return "android.widget.ImageView";
        }
        if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(i10, mY3jR.eLbhX59K())) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final boolean osx7Pl0E(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return sFMiYa.sMxPLer().eImdmIyv() || sFMiYa.sMxPLer().qLLw0g();
    }

    public static final Float zDWsfFRp(androidx.compose.ui.semantics.JQAVH jqavh) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.MY3jR mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavh, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.oZ7qYn());
        if (mY3jR == null || (function1 = (Function1) mY3jR.eszJ2B0a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }
}
