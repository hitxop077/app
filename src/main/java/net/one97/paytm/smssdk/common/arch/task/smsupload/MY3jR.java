package net.one97.paytm.smssdk.common.arch.task.smsupload;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import net.one97.paytm.smssdk.JQAVH;
import p482pn.Payload;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends XbU7b {
    public final String yxejkub;

    public MY3jR() {
        super(dn.RFQ3AA8.MY3jR.eLbhX59K, null, 2, null);
        this.yxejkub = MY3jR.class.getSimpleName();
    }

    @Override // net.one97.paytm.smssdk.common.arch.task.smsupload.XbU7b, p116dn.AAnYcst
    public Object oZ7qYn(p086cn.N1vNRFSd n1vNRFSd, Continuation continuation) {
        List arrayList;
        Objects.toString(n1vNRFSd);
        p750yn.MY3jR mY3jREImdmIyv = eImdmIyv();
        d3penA(!n1vNRFSd.eszJ2B0a().isEmpty() && mY3jREImdmIyv.eszJ2B0a());
        if (!mK94T()) {
            mY3jREImdmIyv = null;
        }
        if (mY3jREImdmIyv == null || (arrayList = mY3jREImdmIyv.aXYSYCVY(n1vNRFSd.eszJ2B0a())) == null) {
            List listEszJ2B0a = n1vNRFSd.eszJ2B0a();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEszJ2B0a, 10));
            Iterator it2 = listEszJ2B0a.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Payload) it2.next()).toUploadEntity());
            }
        }
        Object objCeTXybVl = ceTXybVl(arrayList, continuation);
        return objCeTXybVl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCeTXybVl : Unit.INSTANCE;
    }

    @Override // net.one97.paytm.smssdk.common.arch.task.smsupload.XbU7b, p116dn.AAnYcst
    public boolean rjljd6i() {
        super.rjljd6i();
        super.getName();
        JQAVH jqavh = JQAVH.eszJ2B0a;
        return jqavh.gA0EO() && Lx1jI.eGN7m5(jqavh.oyaOvpOs().getContext());
    }
}
