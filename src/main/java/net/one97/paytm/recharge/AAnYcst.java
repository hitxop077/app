package net.one97.paytm.recharge;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static MY3jR aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: net.one97.paytm.recharge.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1951AAnYcst implements net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public C1951AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void aXYSYCVY(String authErrorResponse) {
            Intrinsics.checkNotNullParameter(authErrorResponse, "authErrorResponse");
            this.eszJ2B0a.aXYSYCVY(authErrorResponse);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void eLbhX59K() {
            net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR.C1956MY3jR.eLbhX59K(this);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void eszJ2B0a(CJRFrequentOrderList frequentOrderList) {
            Intrinsics.checkNotNullParameter(frequentOrderList, "frequentOrderList");
            this.eszJ2B0a.eszJ2B0a(frequentOrderList);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void zDWsfFRp(List list) {
            net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR.C1956MY3jR.eszJ2B0a(this, list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(String str);

        void eszJ2B0a(CJRFrequentOrderList cJRFrequentOrderList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR {
        public final /* synthetic */ MY3jR eszJ2B0a;

        public RFQ3AA8(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void aXYSYCVY(String authErrorResponse) {
            Intrinsics.checkNotNullParameter(authErrorResponse, "authErrorResponse");
            this.eszJ2B0a.aXYSYCVY(authErrorResponse);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void eLbhX59K() {
            net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR.C1956MY3jR.eLbhX59K(this);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void eszJ2B0a(CJRFrequentOrderList frequentOrderList) {
            Intrinsics.checkNotNullParameter(frequentOrderList, "frequentOrderList");
            this.eszJ2B0a.eszJ2B0a(frequentOrderList);
        }

        @Override // net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR
        public void zDWsfFRp(List list) {
            net.one97.paytm.recharge.common.utils.JmXmcSi.MY3jR.C1956MY3jR.eszJ2B0a(this, list);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final CJRFrequentOrderList aXYSYCVY(String str, String str2, boolean z10) {
        CJRFrequentOrderList cJRFrequentOrderList = new CJRFrequentOrderList();
        cJRFrequentOrderList.setOrderList(net.one97.paytm.recharge.common.utils.JmXmcSi.eszJ2B0a.dUI84(str, str2, z10));
        return cJRFrequentOrderList;
    }

    public static final CJRFrequentOrderList eLbhX59K(String str, String str2, boolean z10) {
        CJRFrequentOrderList cJRFrequentOrderListAXYSYCVY = aXYSYCVY(str, str2, z10);
        net.one97.paytm.recharge.common.utils.JmXmcSi.rtsRj();
        return cJRFrequentOrderListAXYSYCVY;
    }

    public static final void eszJ2B0a(String str, String str2, MY3jR recentsListener, boolean z10) {
        Intrinsics.checkNotNullParameter(recentsListener, "recentsListener");
        aXYSYCVY = recentsListener;
        net.one97.paytm.recharge.common.utils.JmXmcSi.qLLw0g(str, str2, new C1951AAnYcst(recentsListener), z10);
    }

    public static final void zDWsfFRp(String str, String str2, MY3jR recentsListener, boolean z10) {
        Intrinsics.checkNotNullParameter(recentsListener, "recentsListener");
        aXYSYCVY = recentsListener;
        net.one97.paytm.recharge.common.utils.JmXmcSi.uTIfLNK0(str, str2, new RFQ3AA8(recentsListener), z10);
    }
}
