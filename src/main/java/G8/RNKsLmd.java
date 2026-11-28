package G8;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 >2\u00060\u0001j\u0002`\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0004J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u001e2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010$R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"LG8/RNKsLmd;", "Lsd/HicDZW;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "ekiPo", "()Ljava/lang/String;", "c", "onResume", "d", "", "enable", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Z)V", "", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "(Landroid/view/View;)V", "LG8/Db8eU7XV;", "njNibPNp", "LG8/Db8eU7XV;", "k1LND7E1", "()LG8/Db8eU7XV;", "fNlKEW8", "(LG8/Db8eU7XV;)V", "locationUtils", "vo5p9AUA", "Z", "fromOpenAcc", "Landroid/widget/Button;", "gmzPK", "Landroid/widget/Button;", "btnGrantPermission", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvGrantPermissionTitle", "xINpNt2d", "grantPermissionDescription", "Landroidx/appcompat/widget/AppCompatImageView;", "fdmP9GD", "Landroidx/appcompat/widget/AppCompatImageView;", "imgLocLogo", "vskcqLTQ", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RNKsLmd extends p562sd.HicDZW {

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AppCompatImageView imgLocLogo;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Button btnGrantPermission;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Db8eU7XV locationUtils;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean fromOpenAcc;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView grantPermissionDescription;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvGrantPermissionTitle;

    /* JADX INFO: renamed from: G8.RNKsLmd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd eszJ2B0a() {
            return new RNKsLmd();
        }

        public Companion() {
        }
    }

    public static final void catQJwg(RNKsLmd rNKsLmd, View view) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        FragmentActivity activity = rNKsLmd.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    public static final void mEx3H(RNKsLmd rNKsLmd, View view) {
        rNKsLmd.c();
        PBUtils.INSTANCE.setEvents("grant_permission_clicked", "GrantPermissionFragment");
        rNKsLmd.a(false);
        if (rNKsLmd.locationUtils != null) {
            rNKsLmd.k1LND7E1().sMxPLer();
        }
    }

    public final void a(View view) {
        this.btnGrantPermission = (Button) view.findViewById(O0DWnU.btn_grant_permission);
        this.tvGrantPermissionTitle = (TextView) view.findViewById(O0DWnU.tv_grant_permission_title);
        this.grantPermissionDescription = (TextView) view.findViewById(O0DWnU.grant_permission_desp);
        this.imgLocLogo = (AppCompatImageView) view.findViewById(O0DWnU.img_loc_logo);
    }

    public final void c() {
        if (this.locationUtils != null) {
            Db8eU7XV db8eU7XVK1LND7E1 = k1LND7E1();
            Button button = null;
            if (!TextUtils.isEmpty(db8eU7XVK1LND7E1 != null ? db8eU7XVK1LND7E1.bsO5Vo() : null)) {
                Db8eU7XV db8eU7XVK1LND7E2 = k1LND7E1();
                String strBsO5Vo = db8eU7XVK1LND7E2 != null ? db8eU7XVK1LND7E2.bsO5Vo() : null;
                Db8eU7XV.MY3jR mY3jR = Db8eU7XV.sRtu3PUY;
                if (StringsKt.equals(strBsO5Vo, mY3jR.ivfTYNl(), true)) {
                    Button button2 = this.btnGrantPermission;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
                    } else {
                        button = button2;
                    }
                    button.setTag(mY3jR.ivfTYNl());
                    return;
                }
            }
            Db8eU7XV db8eU7XVK1LND7E3 = k1LND7E1();
            if (TextUtils.isEmpty(db8eU7XVK1LND7E3 != null ? db8eU7XVK1LND7E3.bsO5Vo() : null)) {
                return;
            }
            Db8eU7XV db8eU7XVK1LND7E4 = k1LND7E1();
            String strBsO5Vo2 = db8eU7XVK1LND7E4 != null ? db8eU7XVK1LND7E4.bsO5Vo() : null;
            Db8eU7XV.MY3jR mY3jR2 = Db8eU7XV.sRtu3PUY;
            if (StringsKt.equals(strBsO5Vo2, mY3jR2.eLbhX59K(), true)) {
                Button button3 = this.btnGrantPermission;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
                } else {
                    button = button3;
                }
                button.setTag(mY3jR2.eLbhX59K());
            }
        }
    }

    public final void d() {
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.sRtu3PUY;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AppCompatImageView appCompatImageView = null;
        if (!mY3jR.aXYSYCVY(contextRequireContext)) {
            if (this.locationUtils != null) {
                k1LND7E1().yxejkub(mY3jR.eLbhX59K());
            }
            TextView textView = this.tvGrantPermissionTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGrantPermissionTitle");
                textView = null;
            }
            textView.setText(getString(YcaGN.grant_loc_permission_v2));
            TextView textView2 = this.grantPermissionDescription;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grantPermissionDescription");
                textView2 = null;
            }
            textView2.setText(getString(YcaGN.grant_loc_permission_desp_v2));
            Button button = this.btnGrantPermission;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
                button = null;
            }
            button.setText(getString(YcaGN.pb_location_grant_permission));
            AppCompatImageView appCompatImageView2 = this.imgLocLogo;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgLocLogo");
            } else {
                appCompatImageView = appCompatImageView2;
            }
            appCompatImageView.setImageResource(UvR31Td.grant_location_permission_logo);
            return;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        if (mY3jR.zDWsfFRp(contextRequireContext2)) {
            return;
        }
        if (this.locationUtils != null) {
            k1LND7E1().yxejkub(mY3jR.ivfTYNl());
        }
        TextView textView3 = this.tvGrantPermissionTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGrantPermissionTitle");
            textView3 = null;
        }
        textView3.setText(getString(YcaGN.loc_services_v2));
        TextView textView4 = this.grantPermissionDescription;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grantPermissionDescription");
            textView4 = null;
        }
        textView4.setText(getString(YcaGN.loc_services_desp_v2));
        Button button2 = this.btnGrantPermission;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
            button2 = null;
        }
        button2.setText(getString(YcaGN.gps_off_grant));
        AppCompatImageView appCompatImageView3 = this.imgLocLogo;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgLocLogo");
        } else {
            appCompatImageView = appCompatImageView3;
        }
        appCompatImageView.setImageResource(UvR31Td.grant_location_permission_logo);
    }

    public final String ekiPo() {
        Button button = this.btnGrantPermission;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
            button = null;
        }
        Object tag = button.getTag();
        if (tag != null) {
            return tag.toString();
        }
        return null;
    }

    public final void fNlKEW8(Db8eU7XV db8eU7XV) {
        Intrinsics.checkNotNullParameter(db8eU7XV, "<set-?>");
        this.locationUtils = db8eU7XV;
    }

    public final Db8eU7XV k1LND7E1() {
        Db8eU7XV db8eU7XV = this.locationUtils;
        if (db8eU7XV != null) {
            return db8eU7XV;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationUtils");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PBUtils.INSTANCE.setEvents("screen_opened", "GrantPermissionFragment");
        return inflater.inflate(QLaNltKD.fragment_bank_grant_permission, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (this.locationUtils != null) {
            k1LND7E1().ivfTYNl(requestCode, permissions, grantResults);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getActivity() == null) {
            return;
        }
        d();
        try {
            uchv3v.N1vNRFSd n1vNRFSdJAM6dcNA = uchv3v.N1vNRFSd.jAM6dcNA();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            if (n1vNRFSdJAM6dcNA.rjljd6i(activity) == 0) {
                a(true);
                return;
            }
            a(false);
            Context context = getContext();
            FragmentActivity activity2 = getActivity();
            Toast.makeText(context, activity2 != null ? activity2.getString(YcaGN.play_services_unavailable) : null, 0).show();
        } catch (Exception unused) {
            a(false);
            Context context2 = getContext();
            FragmentActivity activity3 = getActivity();
            Toast.makeText(context2, activity3 != null ? activity3.getString(YcaGN.play_services_unavailable) : null, 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = null;
        byte b10 = 0;
        byte b11 = 0;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if ((arguments != null ? Boolean.valueOf(arguments.getBoolean("fromOpenAcc")) : null) != null) {
                Bundle arguments2 = getArguments();
                Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("fromOpenAcc", false)) : null;
                Intrinsics.checkNotNull(boolValueOf);
                this.fromOpenAcc = boolValueOf.booleanValue();
            }
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        fNlKEW8(new Db8eU7XV((AppCompatActivity) activity, b11 == true ? 1 : 0, 2, b10 == true ? 1 : 0));
        View viewFindViewById = view.findViewById(O0DWnU.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: G8.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RNKsLmd.catQJwg(this.njNibPNp, view2);
            }
        });
        a(view);
        d();
        Button button2 = this.btnGrantPermission;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: G8.AfGFIA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RNKsLmd.mEx3H(this.njNibPNp, view2);
            }
        });
    }

    public final void a(boolean enable) {
        Button button = this.btnGrantPermission;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrantPermission");
            button = null;
        }
        button.setEnabled(enable);
    }
}
