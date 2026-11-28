package net.one97.paytm.passbook.uthdetails.adapter;

import Hg.CtaMap;
import Hg.Instrument;
import Hg.InstrumentCtasMap;
import Hg.InstrumentDetailsMap;
import Hg.LogoOrder;
import Hg.NameOrder;
import Hg.SourceDetails;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.O5Z56VT6;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.SFMiYa;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b extends RecyclerView.GU39Hcg {
    public LayoutInflater dNE3s;
    public boolean fdmP9GD;
    public O5Z56VT6 gmzPK;
    public p349lb.MY3jR i2VlO;
    public boolean njNibPNp;
    public net.one97.paytm.passbook.uthdetails.JQAVH pz7TsV;
    public boolean vo5p9AUA;
    public List vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;
    public static final MY3jR zigsCJW = new MY3jR(null);
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final AppCompatTextView dNE3s;
        public final LinearLayout fdmP9GD;
        public final TextView gmzPK;
        public final /* synthetic */ XbU7b i2VlO;
        public final ImageView njNibPNp;
        public final ConstraintLayout pz7TsV;
        public final AppCompatImageView vo5p9AUA;
        public final AppCompatTextView vskcqLTQ;
        public final TextView xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Instrument $item;
            Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;
            final /* synthetic */ XbU7b this$1;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.XbU7b$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1777MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Instrument $item;
                final /* synthetic */ LogoOrder $logoOrder;
                final /* synthetic */ NameOrder $nameOrder;
                int label;
                final /* synthetic */ AAnYcst this$0;
                final /* synthetic */ XbU7b this$1;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1777MY3jR(AAnYcst aAnYcst, NameOrder nameOrder, XbU7b xbU7b, Instrument instrument, LogoOrder logoOrder, Continuation<? super C1777MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = aAnYcst;
                    this.$nameOrder = nameOrder;
                    this.this$1 = xbU7b;
                    this.$item = instrument;
                    this.$logoOrder = logoOrder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1777MY3jR(this.this$0, this.$nameOrder, this.this$1, this.$item, this.$logoOrder, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    TextView textView = this.this$0.gmzPK;
                    NameOrder nameOrder = this.$nameOrder;
                    textView.setText(nameOrder != null ? nameOrder.getValue() : null);
                    XbU7b xbU7b = this.this$1;
                    LinearLayout linearLayout = this.this$0.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "access$getLlBankName$p(...)");
                    Instrument instrument = this.$item;
                    Context context = this.this$0.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    XbU7b.rrOpSI(xbU7b, linearLayout, instrument, null, context, false, 20, null);
                    XbU7b xbU7b2 = this.this$1;
                    LogoOrder logoOrder = this.$logoOrder;
                    ImageView imageView = this.this$0.njNibPNp;
                    AppCompatImageView appCompatImageView = this.this$0.vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView, "access$getIvLogo$p(...)");
                    XbU7b.z3luKc(xbU7b2, logoOrder, null, imageView, appCompatImageView, this.this$0.zYD7SXW6, false, false, 96, null);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1777MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Instrument instrument, AAnYcst aAnYcst, XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$item = instrument;
                this.this$0 = aAnYcst;
                this.this$1 = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$item, this.this$0, this.this$1, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
            
                if (r14 == r0) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
            
                if (r14 == r0) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
            
                if (kotlinx.coroutines.HicDZW.dUI84(r14, r6, r13) == r0) goto L40;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
                /*
                    r13 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r13.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L2b
                    if (r1 == r4) goto L27
                    if (r1 == r3) goto L1f
                    if (r1 != r2) goto L17
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto La2
                L17:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                L1f:
                    java.lang.Object r1 = r13.L$0
                    Hg.Gyx10a r1 = (Hg.NameOrder) r1
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto L71
                L27:
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto L47
                L2b:
                    kotlin.ResultKt.throwOnFailure(r14)
                    Hg.JQAVH r14 = r13.$item
                    Hg.W7Cnq5 r14 = r14.getEntityDetails()
                    if (r14 == 0) goto L4b
                    java.util.ArrayList r14 = r14.getNameOrder()
                    if (r14 == 0) goto L4b
                    net.one97.paytm.passbook.utility.RNKsLmd r1 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a
                    r13.label = r4
                    java.lang.Object r14 = r1.jNLC3lHE(r14, r13)
                    if (r14 != r0) goto L47
                    goto La1
                L47:
                    Hg.Gyx10a r14 = (Hg.NameOrder) r14
                    r1 = r14
                    goto L4c
                L4b:
                    r1 = r5
                L4c:
                    Hg.JQAVH r14 = r13.$item
                    Hg.W7Cnq5 r14 = r14.getEntityDetails()
                    if (r14 == 0) goto L85
                    java.util.ArrayList r14 = r14.getLogoOrder()
                    if (r14 == 0) goto L85
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$AAnYcst r4 = r13.this$0
                    net.one97.paytm.passbook.utility.RNKsLmd r6 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a
                    androidx.appcompat.widget.AppCompatImageView r4 = net.one97.paytm.passbook.uthdetails.adapter.XbU7b.AAnYcst.bsO5Vo(r4)
                    android.content.Context r4 = r4.getContext()
                    r13.L$0 = r1
                    r13.label = r3
                    java.lang.Object r14 = r6.yiLiUsMh(r14, r4, r13)
                    if (r14 != r0) goto L71
                    goto La1
                L71:
                    Hg.VI3TfJlk r14 = (Hg.LogoOrder) r14
                    if (r14 == 0) goto L81
                    if (r1 == 0) goto L7c
                    java.lang.String r3 = r1.getValue()
                    goto L7d
                L7c:
                    r3 = r5
                L7d:
                    r14.setName(r3)
                    goto L82
                L81:
                    r14 = r5
                L82:
                    r11 = r14
                L83:
                    r8 = r1
                    goto L87
                L85:
                    r11 = r5
                    goto L83
                L87:
                    kotlinx.coroutines.MNBnd r14 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$AAnYcst$MY3jR$MY3jR r6 = new net.one97.paytm.passbook.uthdetails.adapter.XbU7b$AAnYcst$MY3jR$MY3jR
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$AAnYcst r7 = r13.this$0
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b r9 = r13.this$1
                    Hg.JQAVH r10 = r13.$item
                    r12 = 0
                    r6.<init>(r7, r8, r9, r10, r11, r12)
                    r13.L$0 = r5
                    r13.label = r2
                    java.lang.Object r14 = kotlinx.coroutines.HicDZW.dUI84(r14, r6, r13)
                    if (r14 != r0) goto La2
                La1:
                    return r0
                La2:
                    kotlin.Unit r14 = kotlin.Unit.INSTANCE
                    return r14
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.adapter.XbU7b.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(XbU7b xbU7b, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i2VlO = xbU7b;
            this.njNibPNp = (ImageView) itemView.findViewById(U080F.ivIconBg);
            this.vo5p9AUA = (AppCompatImageView) itemView.findViewById(U080F.ivLogo);
            this.gmzPK = (TextView) itemView.findViewById(U080F.tvName);
            this.zYD7SXW6 = (TextView) itemView.findViewById(U080F.tvLogo);
            this.xINpNt2d = (TextView) itemView.findViewById(U080F.tvDetails);
            this.fdmP9GD = (LinearLayout) itemView.findViewById(U080F.tvBankName);
            this.vskcqLTQ = (AppCompatTextView) itemView.findViewById(U080F.tvCheckBalance);
            this.pz7TsV = (ConstraintLayout) itemView.findViewById(U080F.parentCheckBalance);
            this.dNE3s = (AppCompatTextView) itemView.findViewById(U080F.fromSecondInstrumentTV);
        }

        public final void mK94T(Instrument item) {
            Intrinsics.checkNotNullParameter(item, "item");
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            AppCompatTextView fromSecondInstrumentTV = this.dNE3s;
            Intrinsics.checkNotNullExpressionValue(fromSecondInstrumentTV, "fromSecondInstrumentTV");
            rNKsLmd.ixFdeR(fromSecondInstrumentTV, item.getNarration());
            TextView tvLogo = this.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(tvLogo, "tvLogo");
            NUIvmoc.jAM6dcNA(tvLogo);
            if (this.i2VlO.ceTXybVl()) {
                this.gmzPK.setText(item.getName());
            } else {
                O5Z56VT6 o5z56vt6ETQUrp = this.i2VlO.eTQUrp();
                if (o5z56vt6ETQUrp != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6ETQUrp, null, null, new MY3jR(item, this, this.i2VlO, null), 3, null);
                }
            }
            String closingBalance = item.getClosingBalance();
            if (closingBalance == null || closingBalance.length() == 0) {
                TextView tvDetails = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(tvDetails, "tvDetails");
                NUIvmoc.jAM6dcNA(tvDetails);
            } else if (this.i2VlO.nyeBEo()) {
                TextView tvDetails2 = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(tvDetails2, "tvDetails");
                NUIvmoc.eImdmIyv(tvDetails2, false, 1, null);
                XbU7b xbU7b = this.i2VlO;
                TextView tvDetails3 = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(tvDetails3, "tvDetails");
                String closingBalance2 = item.getClosingBalance();
                if (closingBalance2 == null) {
                    closingBalance2 = "";
                }
                xbU7b.sVizei(tvDetails3, closingBalance2);
            } else {
                TextView tvDetails4 = this.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(tvDetails4, "tvDetails");
                NUIvmoc.jAM6dcNA(tvDetails4);
            }
            XbU7b xbU7b2 = this.i2VlO;
            InstrumentCtasMap ctasMap = item.getCtasMap();
            AppCompatTextView tvCheckBalance = this.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(tvCheckBalance, "tvCheckBalance");
            xbU7b2.myMyVU(ctasMap, tvCheckBalance, this.pz7TsV, this.i2VlO.vskcqLTQ.size());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ TextView $logoTV;
        final /* synthetic */ Bitmap $resource;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(TextView textView, Bitmap bitmap, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$logoTV = textView;
            this.$resource = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$logoTV, this.$resource, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            TextView textView;
            Object objPfHToxF;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TextView textView2 = this.$logoTV;
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                CharSequence text = this.$logoTV.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringsKt.trim(text));
                Bitmap bitmap = this.$resource;
                int iMTWLV = p497q7.Lx1jI.mTWLV(16.0f, this.$logoTV.getContext());
                int iMTWLV2 = p497q7.Lx1jI.mTWLV(16.0f, this.$logoTV.getContext());
                this.L$0 = textView2;
                this.label = 1;
                textView = textView2;
                objPfHToxF = rNKsLmd.pfHToxF(textView, spannableStringBuilder, bitmap, iMTWLV, iMTWLV2, false, (128 & 32) != 0, (128 & 64) != 0 ? 2.0f : 3.5f, (128 & 128) != 0 ? "  " : null, (128 & 256) != 0 ? false : false, this);
                if (objPfHToxF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TextView textView3 = (TextView) this.L$0;
                ResultKt.throwOnFailure(obj);
                textView = textView3;
                objPfHToxF = obj;
            }
            textView.setText((CharSequence) objPfHToxF);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(XbU7b xbU7b, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vo5p9AUA = xbU7b;
            this.njNibPNp = (TextView) itemView.findViewById(U080F.tvName);
        }

        public final String bsO5Vo(List list) {
            ArrayList arrayList;
            String strJoinToString$default;
            String string;
            String value;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InstrumentDetailsMap instrumentDetailsMap = (InstrumentDetailsMap) it2.next();
                    String label = instrumentDetailsMap.getLabel();
                    if (label == null || label.length() == 0 || (value = instrumentDetailsMap.getValue()) == null || value.length() == 0) {
                        string = null;
                    } else {
                        string = StringsKt.trim((CharSequence) (instrumentDetailsMap.getLabel() + " " + instrumentDetailsMap.getValue())).toString();
                    }
                    if (string != null) {
                        arrayList2.add(string);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            if (arrayList == null || (strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null)) == null || strJoinToString$default.length() <= 0) {
                return null;
            }
            return strJoinToString$default;
        }

        public final void n84TFkA9(Instrument item, int i10) {
            String instrumentDetail;
            Intrinsics.checkNotNullParameter(item, "item");
            if (this.vo5p9AUA.vskcqLTQ.size() > 1) {
                instrumentDetail = item.getName();
            } else {
                String strBsO5Vo = bsO5Vo(item.getInstrumentDetailsMap());
                instrumentDetail = strBsO5Vo == null ? item.getInstrumentDetail() : strBsO5Vo;
            }
            sMxPLer(instrumentDetail, this.njNibPNp);
        }

        public final void sMxPLer(String str, TextView textView) {
            if (str == null || str.length() == 0) {
                if (textView != null) {
                    NUIvmoc.jAM6dcNA(textView);
                }
            } else {
                if (textView != null) {
                    NUIvmoc.eImdmIyv(textView, false, 1, null);
                }
                if (textView != null) {
                    textView.setText(str);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ XbU7b aXYSYCVY;
        public final /* synthetic */ boolean dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;
        public final /* synthetic */ boolean ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ TextView osx7Pl0E;
        public final /* synthetic */ ImageView zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $isImageAfterText;
            final /* synthetic */ ImageView $logoIV;
            final /* synthetic */ TextView $logoTV;
            final /* synthetic */ Bitmap $resource;
            final /* synthetic */ String $url;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            boolean Z$0;
            int label;
            final /* synthetic */ XbU7b this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.XbU7b$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1778MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $logoIV;
                final /* synthetic */ Bitmap $resource;
                final /* synthetic */ String $url;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1778MY3jR(ImageView imageView, String str, Bitmap bitmap, Continuation<? super C1778MY3jR> continuation) {
                    super(2, continuation);
                    this.$logoIV = imageView;
                    this.$url = str;
                    this.$resource = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1778MY3jR(this.$logoIV, this.$url, this.$resource, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    NUIvmoc.eImdmIyv(this.$logoIV, false, 1, null);
                    NUIvmoc.bsO5Vo(this.$logoIV, this.$url, NUIvmoc.dUI84(this.$resource), 0, 4, null);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1778MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b xbU7b, boolean z10, ImageView imageView, TextView textView, Bitmap bitmap, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
                this.$isImageAfterText = z10;
                this.$logoIV = imageView;
                this.$logoTV = textView;
                this.$resource = bitmap;
                this.$url = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$isImageAfterText, this.$logoIV, this.$logoTV, this.$resource, this.$url, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:45:0x013f, code lost:
            
                if (r3.hOK23P5(r7, r6, r20) == r14) goto L54;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 380
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.adapter.XbU7b.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(ImageView imageView, XbU7b xbU7b, String str, ImageView imageView2, boolean z10, TextView textView, boolean z11, String str2) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = xbU7b;
            this.eLbhX59K = str;
            this.zDWsfFRp = imageView2;
            this.ivfTYNl = z10;
            this.osx7Pl0E = textView;
            this.dUI84 = z11;
            this.oZ7qYn = str2;
        }

        public static final void eLbhX59K(XbU7b xbU7b, String str, ImageView imageView, ImageView imageView2, boolean z10, TextView textView, boolean z11) {
            xbU7b.d3penA(str, imageView, imageView2, z10, textView, z11);
        }

        public static final void ivfTYNl(ImageView imageView, boolean z10, Bitmap bitmap, XbU7b xbU7b, String str, ImageView imageView2, boolean z11, TextView textView, String str2) {
            if (imageView != null && !z10) {
                imageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), SFMiYa.pass_circle_gray_border));
            }
            if (bitmap == null) {
                xbU7b.d3penA(str, imageView, imageView2, z11, textView, z10);
                return;
            }
            O5Z56VT6 o5z56vt6ETQUrp = xbU7b.eTQUrp();
            if (o5z56vt6ETQUrp != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6ETQUrp, null, null, new MY3jR(xbU7b, z11, imageView2, textView, bitmap, str2, null), 3, null);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            final ImageView imageView = this.eszJ2B0a;
            final XbU7b xbU7b = this.aXYSYCVY;
            final String str = this.eLbhX59K;
            final ImageView imageView2 = this.zDWsfFRp;
            final boolean z10 = this.ivfTYNl;
            final TextView textView = this.osx7Pl0E;
            final boolean z11 = this.dUI84;
            imageView.post(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.adapter.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.N1vNRFSd.eLbhX59K(xbU7b, str, imageView2, imageView, z10, textView, z11);
                }
            });
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
            final ImageView imageView = this.eszJ2B0a;
            final ImageView imageView2 = this.zDWsfFRp;
            final boolean z10 = this.dUI84;
            final XbU7b xbU7b = this.aXYSYCVY;
            final String str = this.eLbhX59K;
            final boolean z11 = this.ivfTYNl;
            final TextView textView = this.osx7Pl0E;
            final String str2 = this.oZ7qYn;
            imageView.post(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.adapter.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.N1vNRFSd.ivfTYNl(imageView2, z10, bitmap, xbU7b, str, imageView, z11, textView, str2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final AppCompatImageView dNE3s;
        public final AppCompatTextView fdmP9GD;
        public final TextView gmzPK;
        public final TextView i2VlO;
        public final LinearLayout njNibPNp;
        public final ImageView pz7TsV;
        public final TextView vo5p9AUA;
        public final AppCompatTextView vskcqLTQ;
        public final ConstraintLayout xINpNt2d;
        public final AppCompatTextView zYD7SXW6;
        public final /* synthetic */ XbU7b zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Instrument $item;
            Object L$0;
            int label;
            final /* synthetic */ RFQ3AA8 this$0;
            final /* synthetic */ XbU7b this$1;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.XbU7b$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1779MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ LogoOrder $logoOrder;
                final /* synthetic */ NameOrder $nameOrder;
                int label;
                final /* synthetic */ RFQ3AA8 this$0;
                final /* synthetic */ XbU7b this$1;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1779MY3jR(RFQ3AA8 rfq3aa8, NameOrder nameOrder, XbU7b xbU7b, LogoOrder logoOrder, Continuation<? super C1779MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = rfq3aa8;
                    this.$nameOrder = nameOrder;
                    this.this$1 = xbU7b;
                    this.$logoOrder = logoOrder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1779MY3jR(this.this$0, this.$nameOrder, this.this$1, this.$logoOrder, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    AppCompatTextView appCompatTextView = this.this$0.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(appCompatTextView, "access$getHeaderName$p(...)");
                    NUIvmoc.eImdmIyv(appCompatTextView, false, 1, null);
                    AppCompatTextView appCompatTextView2 = this.this$0.fdmP9GD;
                    NameOrder nameOrder = this.$nameOrder;
                    appCompatTextView2.setText(nameOrder != null ? nameOrder.getValue() : null);
                    XbU7b xbU7b = this.this$1;
                    LogoOrder logoOrder = this.$logoOrder;
                    ImageView imageView = this.this$0.pz7TsV;
                    AppCompatImageView appCompatImageView = this.this$0.dNE3s;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView, "access$getUserLogo$p(...)");
                    XbU7b.z3luKc(xbU7b, logoOrder, null, imageView, appCompatImageView, this.this$0.i2VlO, false, false, 96, null);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1779MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Instrument instrument, RFQ3AA8 rfq3aa8, XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$item = instrument;
                this.this$0 = rfq3aa8;
                this.this$1 = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$item, this.this$0, this.this$1, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
            
                if (r13 == r0) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
            
                if (r13 == r0) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
            
                if (kotlinx.coroutines.HicDZW.dUI84(r13, r6, r12) == r0) goto L40;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
                /*
                    r12 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r12.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L2b
                    if (r1 == r4) goto L27
                    if (r1 == r3) goto L1f
                    if (r1 != r2) goto L17
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto La0
                L17:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L1f:
                    java.lang.Object r1 = r12.L$0
                    Hg.Gyx10a r1 = (Hg.NameOrder) r1
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L71
                L27:
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L47
                L2b:
                    kotlin.ResultKt.throwOnFailure(r13)
                    Hg.JQAVH r13 = r12.$item
                    Hg.W7Cnq5 r13 = r13.getEntityDetails()
                    if (r13 == 0) goto L4b
                    java.util.ArrayList r13 = r13.getNameOrder()
                    if (r13 == 0) goto L4b
                    net.one97.paytm.passbook.utility.RNKsLmd r1 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a
                    r12.label = r4
                    java.lang.Object r13 = r1.jNLC3lHE(r13, r12)
                    if (r13 != r0) goto L47
                    goto L9f
                L47:
                    Hg.Gyx10a r13 = (Hg.NameOrder) r13
                    r1 = r13
                    goto L4c
                L4b:
                    r1 = r5
                L4c:
                    Hg.JQAVH r13 = r12.$item
                    Hg.W7Cnq5 r13 = r13.getEntityDetails()
                    if (r13 == 0) goto L85
                    java.util.ArrayList r13 = r13.getLogoOrder()
                    if (r13 == 0) goto L85
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$RFQ3AA8 r4 = r12.this$0
                    net.one97.paytm.passbook.utility.RNKsLmd r6 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a
                    androidx.appcompat.widget.AppCompatImageView r4 = net.one97.paytm.passbook.uthdetails.adapter.XbU7b.RFQ3AA8.c1pvtY(r4)
                    android.content.Context r4 = r4.getContext()
                    r12.L$0 = r1
                    r12.label = r3
                    java.lang.Object r13 = r6.yiLiUsMh(r13, r4, r12)
                    if (r13 != r0) goto L71
                    goto L9f
                L71:
                    Hg.VI3TfJlk r13 = (Hg.LogoOrder) r13
                    if (r13 == 0) goto L81
                    if (r1 == 0) goto L7c
                    java.lang.String r3 = r1.getValue()
                    goto L7d
                L7c:
                    r3 = r5
                L7d:
                    r13.setName(r3)
                    goto L82
                L81:
                    r13 = r5
                L82:
                    r10 = r13
                L83:
                    r8 = r1
                    goto L87
                L85:
                    r10 = r5
                    goto L83
                L87:
                    kotlinx.coroutines.MNBnd r13 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$RFQ3AA8$MY3jR$MY3jR r6 = new net.one97.paytm.passbook.uthdetails.adapter.XbU7b$RFQ3AA8$MY3jR$MY3jR
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b$RFQ3AA8 r7 = r12.this$0
                    net.one97.paytm.passbook.uthdetails.adapter.XbU7b r9 = r12.this$1
                    r11 = 0
                    r6.<init>(r7, r8, r9, r10, r11)
                    r12.L$0 = r5
                    r12.label = r2
                    java.lang.Object r13 = kotlinx.coroutines.HicDZW.dUI84(r13, r6, r12)
                    if (r13 != r0) goto La0
                L9f:
                    return r0
                La0:
                    kotlin.Unit r13 = kotlin.Unit.INSTANCE
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.adapter.XbU7b.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(XbU7b xbU7b, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zigsCJW = xbU7b;
            this.njNibPNp = (LinearLayout) itemView.findViewById(U080F.tvName);
            this.vo5p9AUA = (TextView) itemView.findViewById(U080F.tvBalance);
            this.gmzPK = (TextView) itemView.findViewById(U080F.closingBalanceTv);
            this.zYD7SXW6 = (AppCompatTextView) itemView.findViewById(U080F.checkBalanceTv);
            this.xINpNt2d = (ConstraintLayout) itemView.findViewById(U080F.parentCheckBalance);
            this.fdmP9GD = (AppCompatTextView) itemView.findViewById(U080F.tvHeaderName);
            this.vskcqLTQ = (AppCompatTextView) itemView.findViewById(U080F.fromSecondInstrumentTV);
            this.pz7TsV = (ImageView) itemView.findViewById(U080F.ivUserIconBg);
            this.dNE3s = (AppCompatImageView) itemView.findViewById(U080F.userLogo);
            this.i2VlO = (TextView) itemView.findViewById(U080F.tvUserLogo);
        }

        public final void eImdmIyv(Instrument item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (i10 == 0) {
                O5Z56VT6 o5z56vt6ETQUrp = this.zigsCJW.eTQUrp();
                if (o5z56vt6ETQUrp != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6ETQUrp, null, null, new MY3jR(item, this, this.zigsCJW, null), 3, null);
                }
                String narration = item.getNarration();
                if (narration != null) {
                    RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                    AppCompatTextView secondInstrumentTV = this.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(secondInstrumentTV, "secondInstrumentTV");
                    rNKsLmd.ixFdeR(secondInstrumentTV, narration);
                }
            } else {
                AppCompatTextView headerName = this.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(headerName, "headerName");
                NUIvmoc.jAM6dcNA(headerName);
                AppCompatTextView secondInstrumentTV2 = this.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(secondInstrumentTV2, "secondInstrumentTV");
                NUIvmoc.jAM6dcNA(secondInstrumentTV2);
                ImageView userIconBg = this.pz7TsV;
                Intrinsics.checkNotNullExpressionValue(userIconBg, "userIconBg");
                NUIvmoc.jAM6dcNA(userIconBg);
                AppCompatImageView userLogo = this.dNE3s;
                Intrinsics.checkNotNullExpressionValue(userLogo, "userLogo");
                NUIvmoc.jAM6dcNA(userLogo);
                TextView tvUserLogo = this.i2VlO;
                Intrinsics.checkNotNullExpressionValue(tvUserLogo, "tvUserLogo");
                NUIvmoc.jAM6dcNA(tvUserLogo);
            }
            XbU7b xbU7b = this.zigsCJW;
            LinearLayout nameLL = this.njNibPNp;
            Intrinsics.checkNotNullExpressionValue(nameLL, "nameLL");
            TextView textView = this.vo5p9AUA;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            xbU7b.m7KrVcu(nameLL, item, textView, context, true);
            String closingBalance = item.getClosingBalance();
            if (closingBalance != null && closingBalance.length() != 0) {
                if (this.zigsCJW.nyeBEo()) {
                    TextView balanceTV = this.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(balanceTV, "balanceTV");
                    NUIvmoc.eImdmIyv(balanceTV, false, 1, null);
                    XbU7b xbU7b2 = this.zigsCJW;
                    TextView balanceTV2 = this.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(balanceTV2, "balanceTV");
                    String closingBalance2 = item.getClosingBalance();
                    if (closingBalance2 == null) {
                        closingBalance2 = "";
                    }
                    xbU7b2.sVizei(balanceTV2, closingBalance2);
                } else {
                    TextView balanceTV3 = this.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(balanceTV3, "balanceTV");
                    NUIvmoc.jAM6dcNA(balanceTV3);
                }
            }
            XbU7b xbU7b3 = this.zigsCJW;
            InstrumentCtasMap ctasMap = item.getCtasMap();
            AppCompatTextView checkBalanceTV = this.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(checkBalanceTV, "checkBalanceTV");
            xbU7b3.myMyVU(ctasMap, checkBalanceTV, this.xINpNt2d, this.zigsCJW.vskcqLTQ.size());
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1781XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageView $iconBG;
        final /* synthetic */ boolean $isIconBackgroundColorWhite;
        final /* synthetic */ ImageView $logoIV;
        final /* synthetic */ LogoOrder $logoOrder;
        final /* synthetic */ String $logoUrl;
        int label;
        final /* synthetic */ XbU7b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1781XbU7b(LogoOrder logoOrder, XbU7b xbU7b, String str, ImageView imageView, ImageView imageView2, boolean z10, Continuation<? super C1781XbU7b> continuation) {
            super(2, continuation);
            this.$logoOrder = logoOrder;
            this.this$0 = xbU7b;
            this.$logoUrl = str;
            this.$iconBG = imageView;
            this.$logoIV = imageView2;
            this.$isIconBackgroundColorWhite = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1781XbU7b(this.$logoOrder, this.this$0, this.$logoUrl, this.$iconBG, this.$logoIV, this.$isIconBackgroundColorWhite, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String value = this.$logoOrder.getValue();
            if (value != null) {
                XbU7b xbU7b = this.this$0;
                String str = this.$logoUrl;
                ImageView imageView = this.$iconBG;
                ImageView imageView2 = this.$logoIV;
                boolean z10 = this.$isIconBackgroundColorWhite;
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                if (rNKsLmd.nyeBEo(value)) {
                    XbU7b.jdF33N(xbU7b, value, str, imageView, imageView2, false, null, z10, 48, null);
                } else {
                    if (imageView != null && !z10) {
                        imageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), SFMiYa.pass_circle_gray_border));
                    }
                    Context context = imageView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Bitmap bitmapF4bPf = rNKsLmd.f4bPf(context, Uri.parse(value));
                    if (bitmapF4bPf != null) {
                        NUIvmoc.bsO5Vo(imageView2, bitmapF4bPf, NUIvmoc.dUI84(bitmapF4bPf), 0, 4, null);
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1781XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ XbU7b(boolean z10, boolean z11, O5Z56VT6 o5z56vt6, boolean z12, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : o5z56vt6, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? false : z14);
    }

    public static final void eImdmIyv(TextView textView) {
        String string;
        if (textView.getLineCount() > 1) {
            CharSequence text = textView.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            String strHk3cm = GTMLoader.eszJ2B0a.hk3cm();
            int i10 = 0;
            if (!StringsKt.contains$default((CharSequence) string, (CharSequence) strHk3cm, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) string).toString(), new String[]{" "}, false, 0, 6, (Object) null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int size = listSplit$default.size();
                while (i10 < size) {
                    if (i10 == listSplit$default.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ("\n" + listSplit$default.get(i10)));
                    } else {
                        spannableStringBuilder.append((CharSequence) (listSplit$default.get(i10) + " "));
                    }
                    i10++;
                }
                textView.setText(spannableStringBuilder.toString());
                return;
            }
            String string2 = StringsKt.trim((CharSequence) StringsKt.substringBeforeLast$default(string, strHk3cm, (String) null, 2, (Object) null)).toString();
            String string3 = StringsKt.trim((CharSequence) StringsKt.substringAfterLast$default(string, strHk3cm, (String) null, 2, (Object) null)).toString();
            List listSplit$default2 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) string2).toString(), new String[]{" "}, false, 0, 6, (Object) null);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            int size2 = listSplit$default2.size();
            while (i10 < size2) {
                if (i10 == listSplit$default2.size() - 1) {
                    spannableStringBuilder2.append((CharSequence) ("\n" + listSplit$default2.get(i10) + " " + strHk3cm + " " + string3));
                } else {
                    spannableStringBuilder2.append((CharSequence) (listSplit$default2.get(i10) + " "));
                }
                i10++;
            }
            textView.setText(spannableStringBuilder2.toString());
        }
    }

    public static /* synthetic */ void f4bPf(XbU7b xbU7b, String str, ImageView imageView, ImageView imageView2, boolean z10, TextView textView, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            imageView = null;
        }
        if ((i10 & 4) != 0) {
            imageView2 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            textView = null;
        }
        if ((i10 & 32) != 0) {
            z11 = false;
        }
        xbU7b.d3penA(str, imageView, imageView2, z10, textView, z11);
    }

    public static final void gA0EO(XbU7b xbU7b, String str, ImageView imageView, ImageView imageView2, boolean z10, TextView textView) {
        f4bPf(xbU7b, str, imageView, imageView2, z10, textView, false, 32, null);
    }

    public static /* synthetic */ void jdF33N(XbU7b xbU7b, String str, String str2, ImageView imageView, ImageView imageView2, boolean z10, TextView textView, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            textView = null;
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        xbU7b.wtGiK9b(str, str2, imageView, imageView2, z10, textView, z11);
    }

    public static /* synthetic */ void rrOpSI(XbU7b xbU7b, LinearLayout linearLayout, Instrument instrument, TextView textView, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            textView = null;
        }
        TextView textView2 = textView;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        xbU7b.m7KrVcu(linearLayout, instrument, textView2, context, z10);
    }

    public static final void sgXstV(InstrumentCtasMap instrumentCtasMap, View view) {
        String str;
        HashMap<String, String> value;
        net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
        CtaMap description = instrumentCtasMap.getDescription();
        if (description == null || (value = description.getValue()) == null || (str = value.get("deeplink")) == null) {
            str = "";
        }
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        mY3jRAXYSYCVY.fireDeeplink(str, (Activity) context);
    }

    public static final void ydGaB1bU(InstrumentCtasMap instrumentCtasMap, View view) {
        String str;
        HashMap<String, String> value;
        net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
        CtaMap viewUpiLite = instrumentCtasMap.getViewUpiLite();
        if (viewUpiLite == null || (value = viewUpiLite.getValue()) == null || (str = value.get("deeplink")) == null) {
            str = "";
        }
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        mY3jRAXYSYCVY.fireDeeplink(str, (Activity) context);
    }

    public static final void yiLiUsMh(TextView textView, XbU7b xbU7b, Bitmap bitmap) {
        if (textView.getLineCount() > 1) {
            CharSequence text = textView.getText();
            String strHk3cm = GTMLoader.eszJ2B0a.hk3cm();
            Intrinsics.checkNotNull(text);
            if (StringsKt.contains$default(text, (CharSequence) strHk3cm, false, 2, (Object) null)) {
                String string = StringsKt.trim((CharSequence) StringsKt.substringBeforeLast$default(text.toString(), strHk3cm, (String) null, 2, (Object) null)).toString();
                String string2 = StringsKt.trim((CharSequence) StringsKt.substringAfterLast$default(text.toString(), strHk3cm, (String) null, 2, (Object) null)).toString();
                List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) string).toString(), new String[]{" "}, false, 0, 6, (Object) null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int size = listSplit$default.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (i10 == listSplit$default.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ("\n" + listSplit$default.get(i10) + " " + strHk3cm + " " + string2));
                    } else {
                        spannableStringBuilder.append((CharSequence) (listSplit$default.get(i10) + " "));
                    }
                }
                textView.setText(spannableStringBuilder.toString());
            } else {
                List listSplit$default2 = StringsKt.split$default(StringsKt.trim(text), new String[]{" "}, false, 0, 6, (Object) null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                int size2 = listSplit$default2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if (i11 == listSplit$default2.size() - 1) {
                        spannableStringBuilder2.append((CharSequence) ("\n" + listSplit$default2.get(i11)));
                    } else {
                        spannableStringBuilder2.append((CharSequence) (listSplit$default2.get(i11) + " "));
                    }
                }
                textView.setText(spannableStringBuilder2.toString());
            }
            O5Z56VT6 o5z56vt6 = xbU7b.gmzPK;
            if (o5z56vt6 != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6, null, null, new GU39Hcg(textView, bitmap, null), 3, null);
            }
        }
        NUIvmoc.eImdmIyv(textView, false, 1, null);
    }

    public static /* synthetic */ void z3luKc(XbU7b xbU7b, LogoOrder logoOrder, String str, ImageView imageView, ImageView imageView2, TextView textView, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            imageView = null;
        }
        if ((i10 & 16) != 0) {
            textView = null;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            z11 = false;
        }
        xbU7b.fk0tr(logoOrder, str, imageView, imageView2, textView, z10, z11);
    }

    public final void aNB31q(String str, TextView textView, Context context) {
        if (str == null || str.length() <= 0 || textView == null) {
            return;
        }
        textView.setText(context.getString(Gyx10a.passbook_pass_rupee, NUIvmoc.ivfTYNl(Double.parseDouble(str))));
    }

    public final void c1pvtY(final TextView textView, Instrument instrument) {
        textView.post(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.adapter.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.eImdmIyv(textView);
            }
        });
    }

    public final boolean ceTXybVl() {
        return this.fdmP9GD;
    }

    public final void d3penA(String str, ImageView imageView, ImageView imageView2, boolean z10, TextView textView, boolean z11) {
        Context context;
        if (imageView2 == null || (context = imageView2.getContext()) == null) {
            context = textView != null ? textView.getContext() : null;
        }
        if (context != null) {
            try {
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).aXYSYCVY().gbFHS2(null, new W7Cnq5(imageView, z11, this, z10, textView, imageView2, str));
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final O5Z56VT6 eTQUrp() {
        return this.gmzPK;
    }

    public final boolean egsKh() {
        return this.xINpNt2d;
    }

    public final void fIz14cTt(net.one97.paytm.passbook.uthdetails.JQAVH checkBalanceListener) {
        Intrinsics.checkNotNullParameter(checkBalanceListener, "checkBalanceListener");
        this.pz7TsV = checkBalanceListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r1.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.TYPE_KYC_INITIALS) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r5 = r16;
        r6 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r1.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.TYPE_CONTACT_INITIALS) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r1.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.TYPE_KYC_IMAGE) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r1.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.TYPE_URL) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if (r1.equals(p184g0.JD.AKXHYEfN.KbFiOdPjbsAH) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (r13 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        r1 = r13.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        if (r1 == null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        wtGiK9b(r1, r14, r15, r16, r18, r17, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e3, code lost:
    
        if (r1.equals("STRING") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r6 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        if (r18 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ea, code lost:
    
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(r6, false, 1, null);
        r14 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f3, code lost:
    
        if (r15 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        if (r15.length() != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fc, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0101, code lost:
    
        r15 = r13.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0105, code lost:
    
        r14 = r14.aNB31q(r15);
        r6.setText(r13.getValue());
        r6.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(r5.getContext(), net.one97.paytm.passbook.SFMiYa.circle_filled_red));
        r13 = r6.getBackground();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r13, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((android.graphics.drawable.GradientDrawable) r13).setColor(r14.eszJ2B0a());
        r6.setTextColor(r14.aXYSYCVY());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fk0tr(Hg.LogoOrder r13, java.lang.String r14, android.widget.ImageView r15, android.widget.ImageView r16, android.widget.TextView r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.adapter.XbU7b.fk0tr(Hg.VI3TfJlk, java.lang.String, android.widget.ImageView, android.widget.ImageView, android.widget.TextView, boolean, boolean):void");
    }

    public final void gOqrBax(List list, boolean z10) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.fdmP9GD = z10;
        this.vskcqLTQ.clear();
        this.vskcqLTQ = CollectionsKt.toMutableList((Collection) list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vskcqLTQ.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (this.vskcqLTQ.size() > 1) {
            return this.vo5p9AUA ? 2 : 1;
        }
        return this.vo5p9AUA ? 2 : 0;
    }

    public final Object hOK23P5(final TextView textView, final Bitmap bitmap, Continuation continuation) {
        if (textView != null) {
            Boxing.boxBoolean(textView.post(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.adapter.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.yiLiUsMh(textView, this, bitmap);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public final void m7KrVcu(LinearLayout linearLayout, Instrument instrument, TextView textView, Context context, boolean z10) {
        String name;
        String logoUrl;
        ArrayList<LogoOrder> logoOrder;
        LogoOrder logoOrder2;
        String logoUrl2;
        LogoOrder logoOrder3;
        linearLayout.removeAllViews();
        if (z10) {
            ExtensionsKt.n84TFkA9(linearLayout, null, Integer.valueOf(NUIvmoc.qLLw0g(context, net.one97.paytm.passbook.VVpVRy.dimen_8dp)), null, null, 13, null);
        } else {
            ExtensionsKt.n84TFkA9(linearLayout, null, Integer.valueOf(NUIvmoc.qLLw0g(context, net.one97.paytm.passbook.VVpVRy.dimen_6dp)), null, null, 13, null);
        }
        List<InstrumentDetailsMap> instrumentDetailsMap = instrument.getInstrumentDetailsMap();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        List<InstrumentDetailsMap> list = instrumentDetailsMap;
        if (list != null && !list.isEmpty()) {
            NUIvmoc.eImdmIyv(linearLayout, false, 1, null);
            aNB31q(instrument.getAmount(), textView, context);
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 > 0) {
                    layoutParams.topMargin = NUIvmoc.qLLw0g(context, net.one97.paytm.passbook.VVpVRy.dimen_4dp);
                }
                TextView textViewSMxPLer = sMxPLer(instrumentDetailsMap.get(i10), context, layoutParams, null, null);
                if (textViewSMxPLer != null) {
                    ArrayList<LogoOrder> logoOrder4 = instrumentDetailsMap.get(i10).getLogoOrder();
                    if (logoOrder4 == null || (logoOrder3 = (LogoOrder) CollectionsKt.firstOrNull((List) logoOrder4)) == null || (logoUrl2 = logoOrder3.getValue()) == null) {
                        logoUrl2 = instrumentDetailsMap.get(i10).getLogoUrl();
                    }
                    mK94T(textViewSMxPLer, instrument, logoUrl2);
                    linearLayout.addView(textViewSMxPLer);
                }
            }
            return;
        }
        String instrumentDetail = instrument.getInstrumentDetail();
        if ((instrumentDetail == null || instrumentDetail.length() == 0) && ((name = instrument.getName()) == null || name.length() == 0)) {
            NUIvmoc.jAM6dcNA(linearLayout);
            return;
        }
        aNB31q(instrument.getAmount(), textView, context);
        NUIvmoc.eImdmIyv(linearLayout, false, 1, null);
        TextView textViewSMxPLer2 = sMxPLer(null, context, layoutParams, instrument.getInstrumentDetail(), instrument.getName());
        if (textViewSMxPLer2 != null) {
            SourceDetails sourceDetails = instrument.getSourceDetails();
            if (sourceDetails == null || (logoOrder = sourceDetails.getLogoOrder()) == null || (logoOrder2 = (LogoOrder) CollectionsKt.firstOrNull((List) logoOrder)) == null || (logoUrl = logoOrder2.getValue()) == null) {
                logoUrl = instrument.getLogoUrl();
            }
            mK94T(textViewSMxPLer2, instrument, logoUrl);
            linearLayout.addView(textViewSMxPLer2);
        }
    }

    public final void mK94T(TextView textView, Instrument instrument, String str) {
        textView.setContentDescription(net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a.zDWsfFRp(textView.getText().toString()));
        c1pvtY(textView, instrument);
        if (str == null || str.length() == 0) {
            return;
        }
        f4bPf(this, str, null, null, true, textView, false, 38, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void myMyVU(final InstrumentCtasMap instrumentCtasMap, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout, int i10) {
        if ((instrumentCtasMap != null ? instrumentCtasMap.getCheckBalance() : null) != null && net.one97.paytm.passbook.uthdetails.XbU7b.eszJ2B0a.wtGiK9b() && this.pz7TsV != null && constraintLayout != null && constraintLayout.getVisibility() != 0 && !this.zYD7SXW6) {
            RNKsLmd.eszJ2B0a.ixFdeR(appCompatTextView, appCompatTextView.getContext().getString(Gyx10a.check_balance));
            net.one97.paytm.passbook.uthdetails.JQAVH jqavh = this.pz7TsV;
            if (jqavh != null) {
                jqavh.oZ7qYn(constraintLayout);
            }
            appCompatTextView.setOnClickListener(this.pz7TsV);
            net.one97.paytm.passbook.uthdetails.JQAVH jqavh2 = this.pz7TsV;
            NUIvmoc.c1pvtY(appCompatTextView, (jqavh2 != null ? jqavh2.ivfTYNl() : null) != null);
            return;
        }
        if ((instrumentCtasMap != null ? instrumentCtasMap.getDescription() : null) != null) {
            CtaMap description = instrumentCtasMap.getDescription();
            String label = description != null ? description.getLabel() : null;
            if (label != null && label.length() != 0 && !this.zYD7SXW6) {
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                CtaMap description2 = instrumentCtasMap.getDescription();
                rNKsLmd.ixFdeR(appCompatTextView, description2 != null ? description2.getLabel() : null);
                appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.adapter.AAnYcst
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        XbU7b.sgXstV(instrumentCtasMap, view);
                    }
                });
                return;
            }
        }
        if ((instrumentCtasMap != null ? instrumentCtasMap.getViewUpiLite() : null) != null) {
            CtaMap viewUpiLite = instrumentCtasMap.getViewUpiLite();
            String label2 = viewUpiLite != null ? viewUpiLite.getLabel() : null;
            if (label2 == null || label2.length() == 0 || this.zYD7SXW6 || i10 <= 1) {
                return;
            }
            RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
            CtaMap viewUpiLite2 = instrumentCtasMap.getViewUpiLite();
            rNKsLmd2.ixFdeR(appCompatTextView, viewUpiLite2 != null ? viewUpiLite2.getLabel() : null);
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.adapter.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XbU7b.ydGaB1bU(instrumentCtasMap, view);
                }
            });
        }
    }

    public final boolean nyeBEo() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            ((AAnYcst) holder).mK94T((Instrument) this.vskcqLTQ.get(i10));
        } else if (holder instanceof RFQ3AA8) {
            ((RFQ3AA8) holder).eImdmIyv((Instrument) this.vskcqLTQ.get(i10), i10);
        } else if (holder instanceof LNd998w) {
            ((LNd998w) holder).n84TFkA9((Instrument) this.vskcqLTQ.get(i10), i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.dNE3s = LayoutInflater.from(parent.getContext());
        if (i10 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(VI3TfJlk.row_paid_from_detail, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(this, viewInflate);
        }
        if (i10 == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(VI3TfJlk.row_paid_from_detail_multiple_v2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new RFQ3AA8(this, viewInflate2);
        }
        if (i10 != 2) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(VI3TfJlk.row_paid_from_detail, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new AAnYcst(this, viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(VI3TfJlk.row_reference_multiple_only_name, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
        return new LNd998w(this, viewInflate4);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    public final TextView sMxPLer(InstrumentDetailsMap instrumentDetailsMap, Context context, LinearLayout.LayoutParams layoutParams, String str, String str2) {
        String label = instrumentDetailsMap != null ? instrumentDetailsMap.getLabel() : null;
        if (label != null && label.length() != 0) {
            String value = instrumentDetailsMap != null ? instrumentDetailsMap.getValue() : null;
            if (value != null && value.length() != 0) {
                str = (instrumentDetailsMap != null ? instrumentDetailsMap.getLabel() : null) + " " + (instrumentDetailsMap != null ? instrumentDetailsMap.getValue() : null);
            } else if (str == null) {
                str = str2;
            }
        } else if (str == null) {
            str = str2;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setTextAppearance(UvR31Td.rjljd6i(context, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBody));
        textView.setLetterSpacing(0.03f);
        textView.setIncludeFontPadding(true);
        textView.setTextColor(UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralStrong));
        RNKsLmd.eszJ2B0a.ixFdeR(textView, str);
        NUIvmoc.eImdmIyv(textView, false, 1, null);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final void sVizei(TextView textView, String str) {
        NUIvmoc.gOqrBax(textView, str, false, 2, null);
    }

    public final void wtGiK9b(String str, final String str2, final ImageView imageView, final ImageView imageView2, final boolean z10, final TextView textView, boolean z11) {
        try {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), str, null, 2, null).aXYSYCVY().gbFHS2(null, new N1vNRFSd(imageView2, this, str2, imageView, z10, textView, z11, str));
        } catch (Exception unused) {
            imageView2.post(new Runnable() { // from class: net.one97.paytm.passbook.uthdetails.adapter.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.gA0EO(this.njNibPNp, str2, imageView, imageView2, z10, textView);
                }
            });
        }
    }

    public XbU7b(boolean z10, boolean z11, O5Z56VT6 o5z56vt6, boolean z12, boolean z13, boolean z14) {
        this.njNibPNp = z10;
        this.vo5p9AUA = z11;
        this.gmzPK = o5z56vt6;
        this.zYD7SXW6 = z12;
        this.xINpNt2d = z13;
        this.fdmP9GD = z14;
        this.vskcqLTQ = new ArrayList();
        this.i2VlO = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ XbU7b eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;
        public final /* synthetic */ TextView ivfTYNl;
        public final /* synthetic */ ImageView osx7Pl0E;
        public final /* synthetic */ boolean zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ boolean $isImageAfterText;
            final /* synthetic */ ImageView $logoIV;
            final /* synthetic */ String $logoUrl;
            final /* synthetic */ Bitmap $resource;
            final /* synthetic */ TextView $textViewForImage;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            boolean Z$0;
            int label;
            final /* synthetic */ XbU7b this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.adapter.XbU7b$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1780MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $logoIV;
                final /* synthetic */ String $logoUrl;
                final /* synthetic */ Bitmap $resource;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1780MY3jR(ImageView imageView, String str, Bitmap bitmap, Continuation<? super C1780MY3jR> continuation) {
                    super(2, continuation);
                    this.$logoIV = imageView;
                    this.$logoUrl = str;
                    this.$resource = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1780MY3jR(this.$logoIV, this.$logoUrl, this.$resource, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ImageView imageView = this.$logoIV;
                    if (imageView != null) {
                        NUIvmoc.eImdmIyv(imageView, false, 1, null);
                    }
                    ImageView imageView2 = this.$logoIV;
                    if (imageView2 != null) {
                        NUIvmoc.bsO5Vo(imageView2, this.$logoUrl, NUIvmoc.dUI84(this.$resource), 0, 4, null);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1780MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(XbU7b xbU7b, boolean z10, TextView textView, Bitmap bitmap, ImageView imageView, String str, Bitmap bitmap2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = xbU7b;
                this.$isImageAfterText = z10;
                this.$textViewForImage = textView;
                this.$bitmap = bitmap;
                this.$logoIV = imageView;
                this.$logoUrl = str;
                this.$resource = bitmap2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$isImageAfterText, this.$textViewForImage, this.$bitmap, this.$logoIV, this.$logoUrl, this.$resource, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:57:0x0173, code lost:
            
                if (r5.hOK23P5(r8, r7, r20) == r14) goto L66;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 433
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthdetails.adapter.XbU7b.W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public W7Cnq5(ImageView imageView, boolean z10, XbU7b xbU7b, boolean z11, TextView textView, ImageView imageView2, String str) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = z10;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = z11;
            this.ivfTYNl = textView;
            this.osx7Pl0E = imageView2;
            this.dUI84 = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null && !this.aXYSYCVY) {
                imageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), SFMiYa.pass_circle_gray_border));
            }
            if (bitmap != null) {
                XbU7b xbU7b = this.eLbhX59K;
                boolean z10 = this.zDWsfFRp;
                TextView textView = this.ivfTYNl;
                ImageView imageView2 = this.osx7Pl0E;
                String str = this.dUI84;
                O5Z56VT6 o5z56vt6ETQUrp = xbU7b.eTQUrp();
                if (o5z56vt6ETQUrp != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6ETQUrp, null, null, new MY3jR(xbU7b, z10, textView, bitmap, imageView2, str, bitmap, null), 3, null);
                }
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
