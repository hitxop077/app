package M8;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.ppssdk.model.BankPPSShareToWhatsAppModel;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LM8/B7egvu;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "LM8/FtzTzIH2;", "Lkotlinx/coroutines/QLaNltKD;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B7egvu extends com.google.android.material.bottomsheet.RFQ3AA8 implements FtzTzIH2, kotlinx.coroutines.QLaNltKD {
    public static final /* synthetic */ int dNE3s = 0;
    public BankPPSShareToWhatsAppModel gmzPK;
    public H8UuVVi vo5p9AUA;
    public ArrayList xINpNt2d;
    public SQB1Upd zYD7SXW6;
    public final /* synthetic */ kotlinx.coroutines.QLaNltKD njNibPNp = kotlinx.coroutines.YcaGN.aXYSYCVY();
    public final ArrayList fdmP9GD = new ArrayList();
    public final Lazy vskcqLTQ = LazyKt.lazy(new Function0() { // from class: M8.ZTkvew3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return B7egvu.zECWbFJ(this.njNibPNp);
        }
    });
    public final Lazy pz7TsV = LazyKt.lazy(new Function0() { // from class: M8.ZQB7k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return B7egvu.wPmIc(this.njNibPNp);
        }
    });

    public static final void dxmdhl6(B7egvu b7egvu, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            Context context = b7egvu.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, PxxW8Q1.bank_pps_transparent));
            }
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final Intent wPmIc(B7egvu b7egvu) {
        FragmentActivity activity = b7egvu.getActivity();
        if (activity != null) {
            return ypmo8tp.AliKj1I.MY3jR.zDWsfFRp(activity).zPJpxWz("image/png").dUI84(b7egvu.tGEOvI2().getBitmapUri()).rjljd6i(b7egvu.tGEOvI2().getShareableMsg()).ivfTYNl();
        }
        return null;
    }

    public static final void yhZm6(B7egvu b7egvu, View view) {
        b7egvu.dismiss();
    }

    public static final ShimmerFrameLayout zECWbFJ(B7egvu b7egvu) {
        return b7egvu.lF33E().fdmP9GD.njNibPNp;
    }

    public static final void zQo6G(B7egvu b7egvu, View view) {
        b7egvu.c();
    }

    public final void d() {
        lF33E().xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: M8.VX4rr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                B7egvu.oXxpXY(this.njNibPNp, view);
            }
        });
        lF33E().vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: M8.ZnYtB8l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                B7egvu.zQo6G(this.njNibPNp, view);
            }
        });
        lF33E().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: M8.DrXCNOo9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                B7egvu.yhZm6(this.njNibPNp, view);
            }
        });
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public final CoroutineContext getCoroutineContext() {
        return this.njNibPNp.getCoroutineContext();
    }

    public final H8UuVVi lF33E() {
        H8UuVVi h8UuVVi = this.vo5p9AUA;
        if (h8UuVVi != null) {
            return h8UuVVi;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void oBgel(WywG0aI appDetails) {
        Intrinsics.checkNotNullParameter(appDetails, "appDetails");
        try {
            Intent intent = (Intent) this.pz7TsV.getValue();
            if (intent != null) {
                String str = appDetails.eLbhX59K;
                if (str == null || str.length() == 0) {
                    Intrinsics.checkNotNullExpressionValue(intent.setPackage(appDetails.aXYSYCVY), "setPackage(...)");
                } else {
                    intent.setComponent(new ComponentName(appDetails.aXYSYCVY, appDetails.eLbhX59K));
                    Unit unit = Unit.INSTANCE;
                }
                startActivity(intent);
                dismiss();
            }
        } catch (Exception unused) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                String string = getString(DfHk7.bank_pps_no_app_found);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                BankPpsExtensions.showToast$default(bankPpsExtensions, activity, string, 0, 2, (Object) null);
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable("SHARE_DETAILS");
            Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.paytmbank.ppssdk.model.BankPPSShareToWhatsAppModel");
            BankPPSShareToWhatsAppModel bankPPSShareToWhatsAppModel = (BankPPSShareToWhatsAppModel) parcelable;
            Intrinsics.checkNotNullParameter(bankPPSShareToWhatsAppModel, "<set-?>");
            this.gmzPK = bankPPSShareToWhatsAppModel;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: M8.AL02fFI
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                B7egvu.dxmdhl6(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewEszJ2B0a;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(SvaBAkIt.bank_pps_fragment_bottomsheet_share_to_whats_app, (ViewGroup) null, false);
        int i10 = KeEzd6Yp.apps_rv;
        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
        if (recyclerView != null) {
            i10 = KeEzd6Yp.close_iv;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
            if (imageView != null) {
                i10 = KeEzd6Yp.end_gl;
                if (((Guideline) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                    i10 = KeEzd6Yp.nameInitialsTv;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                    if (textView != null) {
                        i10 = KeEzd6Yp.othersAppTv;
                        if (((TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                            i10 = KeEzd6Yp.share_to_others_tv;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                            if (textView2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.shimmer_fl))) != null) {
                                QChIE25g qChIE25g = new QChIE25g((ShimmerFrameLayout) viewEszJ2B0a);
                                i10 = KeEzd6Yp.start_gl;
                                if (((Guideline) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                    i10 = KeEzd6Yp.title_tv;
                                    if (((TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                        i10 = KeEzd6Yp.topGl;
                                        if (((Guideline) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                            i10 = KeEzd6Yp.user_cl;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                            if (constraintLayout != null) {
                                                i10 = KeEzd6Yp.user_iv;
                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                if (imageView2 != null) {
                                                    i10 = KeEzd6Yp.user_name_tv;
                                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                    if (textView3 != null) {
                                                        i10 = KeEzd6Yp.user_phone_tv;
                                                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10);
                                                        if (textView4 != null) {
                                                            i10 = KeEzd6Yp.whats_app_iv;
                                                            if (((ImageView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                H8UuVVi h8UuVVi = new H8UuVVi((ConstraintLayout) viewInflate, recyclerView, imageView, textView, textView2, qChIE25g, constraintLayout, imageView2, textView3, textView4);
                                                                Intrinsics.checkNotNullParameter(h8UuVVi, "<set-?>");
                                                                this.vo5p9AUA = h8UuVVi;
                                                                ConstraintLayout constraintLayout2 = lF33E().njNibPNp;
                                                                Intrinsics.checkNotNullExpressionValue(constraintLayout2, "getRoot(...)");
                                                                return constraintLayout2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (((ShimmerFrameLayout) this.vskcqLTQ.getValue()).isShown()) {
            ((ShimmerFrameLayout) this.vskcqLTQ.getValue()).zDWsfFRp();
        }
        kotlinx.coroutines.YcaGN.osx7Pl0E(this, null, 1, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        RecyclerView appsRv = lF33E().vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(appsRv, "appsRv");
        bankPpsExtensions.gone(appsRv);
        bankPpsExtensions.show((ShimmerFrameLayout) this.vskcqLTQ.getValue());
        ((ShimmerFrameLayout) this.vskcqLTQ.getValue()).eLbhX59K();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this, null, null, new UjGBKKw(this, null), 3, null);
    }

    @Override // androidx.fragment.app.VVpVRy
    public final void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.tV9jQB5() || manager.ixFdeR()) {
            return;
        }
        super.show(manager, str);
    }

    public final BankPPSShareToWhatsAppModel tGEOvI2() {
        BankPPSShareToWhatsAppModel bankPPSShareToWhatsAppModel = this.gmzPK;
        if (bankPPSShareToWhatsAppModel != null) {
            return bankPPSShareToWhatsAppModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataModel");
        return null;
    }

    public final void c() {
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setAction(jGfEYZZVjlBl.bchssaUbTxaK);
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", tGEOvI2().getBitmapUri());
            intent.putExtra("jid", "91" + tGEOvI2().getUserDetails().getPhone() + "@s.whatsapp.net");
            intent.putExtra("android.intent.extra.TEXT", tGEOvI2().getShareableMsg());
            intent.setPackage("com.whatsapp");
            startActivity(intent);
            dismiss();
        } catch (Exception e10) {
            BankPpsExtensions.INSTANCE.printStackTraceIfDebug(e10);
        }
    }

    public static final void oXxpXY(B7egvu b7egvu, View view) {
        b7egvu.getClass();
        b7egvu.oBgel(new WywG0aI("Whats App", "com.whatsapp", zkhTrzmEWKTQ.zdiLtOafsw, null));
    }
}
