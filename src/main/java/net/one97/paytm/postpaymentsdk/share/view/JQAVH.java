package net.one97.paytm.postpaymentsdk.share.view;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.postpaymentsdk.share.model.ShareToWhatsAppModel;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import ypmo8tp.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 b2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0010\u0010\n\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J!\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010N\u001a\u0012\u0012\u0004\u0012\u00020\r0Jj\b\u0012\u0004\u0012\u00020\r`K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010]\u001a\u0004\u0018\u00010Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010Q\u001a\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b_\u0010`¨\u0006d"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/JQAVH;", "Lsd/W7Cnq5;", "Lbl/N1vNRFSd;", "Lkotlinx/coroutines/QLaNltKD;", "<init>", "()V", "", "zHXKq7", "eLTtT", "egPsQi", "l67YuttP", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ldl/MY3jR;", "y2LsG", "()Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroy", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", SFMiYa.CLOSE_ACTION, "hvhb3", "appDetails", "ajI4U", "(Ldl/MY3jR;)V", "oTNo2", "verQq", "LTk/AAnYcst;", "vo5p9AUA", "LTk/AAnYcst;", "xdu68", "()LTk/AAnYcst;", "aDAs2Wj", "(LTk/AAnYcst;)V", "binding", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareToWhatsAppModel;", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareToWhatsAppModel;", "cHqesYC", "()Lnet/one97/paytm/postpaymentsdk/share/model/ShareToWhatsAppModel;", "ujRx4Hw0", "(Lnet/one97/paytm/postpaymentsdk/share/model/ShareToWhatsAppModel;)V", "dataModel", "Lcl/AAnYcst;", "zYD7SXW6", "Lcl/AAnYcst;", "eYV4OT", "()Lcl/AAnYcst;", "dtqdTx", "(Lcl/AAnYcst;)V", "adapter", "xINpNt2d", "Ljava/util/List;", "originalAppsList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fdmP9GD", "Ljava/util/ArrayList;", "appsList", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "vskcqLTQ", "Lkotlin/Lazy;", "rVUZ0kT", "()Lcom/facebook/shimmer/ShimmerFrameLayout;", "shimmerFl", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "pz7TsV", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "Landroid/content/Intent;", "dNE3s", "bPMWP", "()Landroid/content/Intent;", "shareIntent", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "i2VlO", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH extends p562sd.W7Cnq5 implements p054bl.N1vNRFSd, QLaNltKD {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ShareToWhatsAppModel dataModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Tk.AAnYcst binding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public List originalAppsList;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p084cl.AAnYcst adapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;
    public static final String ca3iT = JQAVH.class.getSimpleName();
    public final /* synthetic */ QLaNltKD njNibPNp = YcaGN.aXYSYCVY();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ArrayList appsList = new ArrayList();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy shimmerFl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.share.view.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JQAVH.b2Rm3GCi(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy shareIntent = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.share.view.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JQAVH.xUx1Ru(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = JQAVH.this;
                this.label = 1;
                if (jqavh.l67YuttP(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JQAVH.this.eLTtT();
            JQAVH.this.zHXKq7();
            JQAVH.this.rVUZ0kT().zDWsfFRp();
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            mY3jR.aXYSYCVY(JQAVH.this.rVUZ0kT());
            RecyclerView appsRv = JQAVH.this.xdu68().vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(appsRv, "appsRv");
            mY3jR.qLLw0g(appsRv);
            JQAVH.this.dtqdTx(new p084cl.AAnYcst(JQAVH.this.appsList, JQAVH.this));
            JQAVH.this.xdu68().vo5p9AUA.setAdapter(JQAVH.this.eYV4OT());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.share.view.JQAVH$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH aXYSYCVY(ShareToWhatsAppModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            JQAVH jqavh = new JQAVH();
            Bundle bundle = new Bundle();
            bundle.putParcelable("SHARE_DETAILS", data);
            jqavh.setArguments(bundle);
            return jqavh;
        }

        public final String eszJ2B0a() {
            return JQAVH.ca3iT;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JQAVH jqavh = JQAVH.this;
            jqavh.originalAppsList = jqavh.y2LsG();
            JQAVH.this.appsList.clear();
            List list = JQAVH.this.originalAppsList;
            List list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
                list = null;
            }
            if (list.size() <= 7) {
                ArrayList arrayList = JQAVH.this.appsList;
                List list3 = JQAVH.this.originalAppsList;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
                } else {
                    list2 = list3;
                }
                return Boxing.boxBoolean(arrayList.addAll(list2));
            }
            ArrayList arrayList2 = JQAVH.this.appsList;
            List list4 = JQAVH.this.originalAppsList;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
                list4 = null;
            }
            arrayList2.addAll(list4.subList(0, 7));
            Context context = JQAVH.this.getContext();
            if (context == null) {
                return null;
            }
            JQAVH jqavh2 = JQAVH.this;
            String string = context.getString(Sk.GU39Hcg.pps_more_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return Boxing.boxBoolean(jqavh2.appsList.add(new p114dl.MY3jR(string, "MORE", null, epklhjf.MY3jR.aXYSYCVY(context, Sk.LNd998w.ic_pps_more), 4, null)));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final ShimmerFrameLayout b2Rm3GCi(JQAVH jqavh) {
        return jqavh.xdu68().dNE3s.getRoot();
    }

    private final void egPsQi() {
        if (getContext() != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            ImageView userIv = xdu68().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(userIv, "userIv");
            String profile = cHqesYC().getUserDetails().getProfile();
            TextView nameInitialsTv = xdu68().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
            o5z56vt6.hk3cm(userIv, profile, nameInitialsTv, cHqesYC().getUserDetails().getName(), cHqesYC().getUserDetails().getProfileBgColor(), cHqesYC().getUserDetails().getProfileTextColor(), (64 & 64) != 0 ? null : null);
        }
    }

    public static final void iQdQxA(JQAVH jqavh, View view) {
        jqavh.verQq();
    }

    public static final void ii763sXT(JQAVH jqavh, View view) {
        jqavh.close();
    }

    public static final void k5jtefQd(JQAVH jqavh, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            if (jqavh.getContext() != null) {
                frameLayout.setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
            }
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final void wfoNLtWI(JQAVH jqavh, View view) {
        jqavh.oTNo2();
    }

    public static final Intent xUx1Ru(JQAVH jqavh) {
        FragmentActivity activity = jqavh.getActivity();
        if (activity != null) {
            return AliKj1I.MY3jR.zDWsfFRp(activity).zPJpxWz("image/png").dUI84(jqavh.cHqesYC().getBitmapUri()).rjljd6i(jqavh.cHqesYC().getShareableMsg()).ivfTYNl();
        }
        return null;
    }

    public final void aDAs2Wj(Tk.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.binding = aAnYcst;
    }

    @Override // p054bl.N1vNRFSd
    public void ajI4U(p114dl.MY3jR appDetails) {
        Intrinsics.checkNotNullParameter(appDetails, "appDetails");
        try {
            Intent intentBPMWP = bPMWP();
            if (intentBPMWP != null) {
                String strEszJ2B0a = appDetails.eszJ2B0a();
                if (strEszJ2B0a == null || strEszJ2B0a.length() == 0) {
                    Intrinsics.checkNotNullExpressionValue(intentBPMWP.setPackage(appDetails.zDWsfFRp()), "setPackage(...)");
                } else {
                    intentBPMWP.setComponent(new ComponentName(appDetails.zDWsfFRp(), appDetails.eszJ2B0a()));
                    Unit unit = Unit.INSTANCE;
                }
                startActivity(intentBPMWP);
                dismiss();
            }
        } catch (Exception e10) {
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(getContext(), e10, "WhatsAppAppShareBSFragment.openApps", "share_app_open", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.HIGH);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                String string = getString(Sk.GU39Hcg.no_app_found);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                p236hl.MY3jR.mTWLV(mY3jR, activity, string, 0, 2, null);
            }
        }
    }

    public final Intent bPMWP() {
        return (Intent) this.shareIntent.getValue();
    }

    public final ShareToWhatsAppModel cHqesYC() {
        ShareToWhatsAppModel shareToWhatsAppModel = this.dataModel;
        if (shareToWhatsAppModel != null) {
            return shareToWhatsAppModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataModel");
        return null;
    }

    public void close() {
        dismiss();
    }

    public final void dtqdTx(p084cl.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.adapter = aAnYcst;
    }

    public final void eLTtT() {
        xdu68().cOkM2.setText(cHqesYC().getUserDetails().getName());
        xdu68().sRtu3PUY.setText(cHqesYC().getUserDetails().getPhone());
        egPsQi();
    }

    public final p084cl.AAnYcst eYV4OT() {
        p084cl.AAnYcst aAnYcst = this.adapter;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp.getCoroutineContext();
    }

    @Override // p054bl.N1vNRFSd
    public void hvhb3() {
        List list = this.originalAppsList;
        List list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
            list = null;
        }
        int size = this.appsList.size();
        List list3 = this.originalAppsList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalAppsList");
        } else {
            list2 = list3;
        }
        List listSubList = list.subList(size, list2.size());
        int size2 = this.appsList.size();
        this.appsList.addAll(listSubList);
        eYV4OT().notifyItemRangeInserted(size2, listSubList.size());
    }

    public final Object l67YuttP(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public void oTNo2() {
        ajI4U(p114dl.MY3jR.ivfTYNl.aXYSYCVY());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable("SHARE_DETAILS");
            Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type net.one97.paytm.postpaymentsdk.share.model.ShareToWhatsAppModel");
            ujRx4Hw0((ShareToWhatsAppModel) parcelable);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.analyticsViewModel = (PostPaymentAnalyticsViewModel) new KpPYc30(activity).eszJ2B0a(PostPaymentAnalyticsViewModel.class);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.postpaymentsdk.share.view.LNd998w
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                JQAVH.k5jtefQd(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        aDAs2Wj(Tk.AAnYcst.eLbhX59K(inflater));
        ConstraintLayout root = xdu68().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (rVUZ0kT().isShown()) {
            rVUZ0kT().zDWsfFRp();
        }
        YcaGN.osx7Pl0E(this, null, 1, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        RecyclerView appsRv = xdu68().vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(appsRv, "appsRv");
        mY3jR.eszJ2B0a(appsRv);
        mY3jR.q1ORKN(rVUZ0kT());
        rVUZ0kT().eLbhX59K();
        Lx1jI.zDWsfFRp(this, null, null, new AAnYcst(null), 3, null);
    }

    public final ShimmerFrameLayout rVUZ0kT() {
        return (ShimmerFrameLayout) this.shimmerFl.getValue();
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.tV9jQB5() || manager.ixFdeR()) {
            return;
        }
        Fragment fragmentIQPti = manager.iQPti(tag);
        if (fragmentIQPti == null || !fragmentIQPti.isVisible()) {
            super.show(manager, tag);
        }
    }

    public final void ujRx4Hw0(ShareToWhatsAppModel shareToWhatsAppModel) {
        Intrinsics.checkNotNullParameter(shareToWhatsAppModel, "<set-?>");
        this.dataModel = shareToWhatsAppModel;
    }

    public void verQq() {
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setAction("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", cHqesYC().getBitmapUri());
            intent.putExtra("jid", "91" + cHqesYC().getUserDetails().getPhone() + "@s.whatsapp.net");
            intent.putExtra("android.intent.extra.TEXT", cHqesYC().getShareableMsg());
            intent.setPackage("com.whatsapp");
            startActivity(intent);
            dismiss();
        } catch (Exception e10) {
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(getContext(), e10, "WhatsAppAppShareBSFragment.openWhatsAppForUser", "whatsapp_share", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.HIGH);
        }
    }

    public final Tk.AAnYcst xdu68() {
        Tk.AAnYcst aAnYcst = this.binding;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final List y2LsG() {
        Intent intentBPMWP;
        ArrayList arrayList = new ArrayList();
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && (intentBPMWP = bPMWP()) != null) {
                List<ResolveInfo> listQueryIntentActivities = activity.getApplicationContext().getPackageManager().queryIntentActivities(intentBPMWP, 0);
                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    p114dl.MY3jR.C1320MY3jR c1320MY3jR = p114dl.MY3jR.ivfTYNl;
                    Context applicationContext = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Intrinsics.checkNotNull(resolveInfo);
                    arrayList.add(c1320MY3jR.eszJ2B0a(applicationContext, resolveInfo));
                }
            }
        } catch (Exception e10) {
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(getContext(), e10, "WhatsAppAppShareBSFragment.getResolvedAppsList", "resolve_apps", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.MEDIUM);
        }
        return arrayList;
    }

    public final void zHXKq7() {
        xdu68().pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.share.view.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.wfoNLtWI(this.njNibPNp, view);
            }
        });
        xdu68().bBHqyf.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.share.view.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.iQdQxA(this.njNibPNp, view);
            }
        });
        xdu68().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.share.view.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.ii763sXT(this.njNibPNp, view);
            }
        });
    }
}
