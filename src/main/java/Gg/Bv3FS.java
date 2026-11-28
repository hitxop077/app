package Gg;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u0004*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00042\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u00042\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u0019H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003R*\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u00109\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0018\u0010;\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00104R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006G"}, d2 = {"LGg/Bv3FS;", "Lsd/HicDZW;", "<init>", "()V", "", "wPmIc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/widget/TextView;", "", "isBold", "zECWbFJ", "(Landroid/widget/TextView;Z)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/packageScanner/RFQ3AA8;", "Lkotlin/collections/ArrayList;", "installedAppList", "eKMa02P", "(Ljava/util/ArrayList;)V", "tGEOvI2", "isOptionOneSelected", "lF33E", "(Z)V", "kizXFy", "oBgel", "njNibPNp", "Ljava/util/ArrayList;", "LFg/MY3jR;", "vo5p9AUA", "LFg/MY3jR;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "gmzPK", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/RadioButton;", "zYD7SXW6", "Landroid/widget/RadioButton;", "option1rb", "xINpNt2d", "option2rb", "fdmP9GD", "Landroid/widget/TextView;", "mUserConsentText1", "vskcqLTQ", "mUserConsentText1hindi", "pz7TsV", "mUserConsentText2", "dNE3s", "mUserConsentText2hindi", "i2VlO", "Z", "isRemoteAppinstalledByFraudcall", "zigsCJW", "mTextViewProceed", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ca3iT", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mUserConsent_onelayout", "bBHqyf", "mUserConsent_twolayout", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends p562sd.HicDZW {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ConstraintLayout mUserConsent_twolayout;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ConstraintLayout mUserConsent_onelayout;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mUserConsentText2hindi;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mUserConsentText1;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mUserConsentText2;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Fg.MY3jR adapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mUserConsentText1hindi;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public RadioButton option2rb;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RadioButton option1rb;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mTextViewProceed;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList installedAppList = new ArrayList();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isRemoteAppinstalledByFraudcall = true;

    public static final void dxmdhl6(Bv3FS bv3FS, View view) {
        RadioButton radioButton = bv3FS.option1rb;
        if (radioButton != null) {
            radioButton.setChecked(true);
        }
    }

    public static final void ncaY0ovd(Bv3FS bv3FS, CompoundButton buttonView, boolean z10) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        if (z10) {
            bv3FS.isRemoteAppinstalledByFraudcall = false;
            RadioButton radioButton = bv3FS.option1rb;
            if (radioButton != null) {
                radioButton.setChecked(false);
            }
            bv3FS.lF33E(false);
        }
    }

    public static final void oXxpXY(Bv3FS bv3FS, View view) {
        RadioButton radioButton = bv3FS.option2rb;
        if (radioButton != null) {
            radioButton.setChecked(true);
        }
    }

    private final void wPmIc() {
        View view = getView();
        this.mUserConsent_onelayout = view != null ? (ConstraintLayout) view.findViewById(R.id.user_consent1_layout) : null;
        View view2 = getView();
        this.mUserConsent_twolayout = view2 != null ? (ConstraintLayout) view2.findViewById(R.id.user_consent2_layout) : null;
        View view3 = getView();
        this.option1rb = view3 != null ? (RadioButton) view3.findViewById(R.id.radio_button_1) : null;
        View view4 = getView();
        this.mTextViewProceed = view4 != null ? (TextView) view4.findViewById(R.id.proceed) : null;
        View view5 = getView();
        this.option2rb = view5 != null ? (RadioButton) view5.findViewById(R.id.radio_button_2) : null;
        View view6 = getView();
        this.mUserConsentText1 = view6 != null ? (TextView) view6.findViewById(R.id.tv_user_consent1) : null;
        View view7 = getView();
        this.mUserConsentText1hindi = view7 != null ? (TextView) view7.findViewById(R.id.tv_user_consent1_hindi) : null;
        View view8 = getView();
        this.mUserConsentText2 = view8 != null ? (TextView) view8.findViewById(R.id.tv_user_consent2) : null;
        View view9 = getView();
        this.mUserConsentText2hindi = view9 != null ? (TextView) view9.findViewById(R.id.tv_user_consent2_hindi) : null;
        ConstraintLayout constraintLayout = this.mUserConsent_onelayout;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: Gg.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view10) {
                    Bv3FS.dxmdhl6(this.njNibPNp, view10);
                }
            });
        }
        ConstraintLayout constraintLayout2 = this.mUserConsent_twolayout;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: Gg.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view10) {
                    Bv3FS.oXxpXY(this.njNibPNp, view10);
                }
            });
        }
    }

    public static final void yhZm6(Bv3FS bv3FS, CompoundButton buttonView, boolean z10) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        if (z10) {
            bv3FS.isRemoteAppinstalledByFraudcall = true;
            RadioButton radioButton = bv3FS.option2rb;
            if (radioButton != null) {
                radioButton.setChecked(false);
            }
            bv3FS.lF33E(true);
        }
    }

    public static final void zQo6G(Bv3FS bv3FS, View view) {
        if (bv3FS.isRemoteAppinstalledByFraudcall) {
            new AAnYcst().show(bv3FS.getChildFragmentManager().rtsRj(), AAnYcst.class.getName());
        } else {
            new LNd998w().show(bv3FS.getChildFragmentManager().rtsRj(), LNd998w.class.getName());
        }
    }

    public final void eKMa02P(ArrayList installedAppList) {
        Fg.MY3jR mY3jR = this.adapter;
        if (mY3jR != null) {
            mY3jR.updateList(installedAppList);
        }
    }

    public final void kizXFy(ArrayList installedAppList) {
        if (getContext() != null) {
            this.adapter = new Fg.MY3jR(getContext(), installedAppList);
            View view = getView();
            RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.recycler_view) : null;
            this.recyclerView = recyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            }
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.adapter);
            }
        }
    }

    public final void lF33E(boolean isOptionOneSelected) {
        if (isOptionOneSelected) {
            Context context = getContext();
            if (context != null) {
                TextView textView = this.mUserConsentText1;
                if (textView != null) {
                    textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.home_tag_color));
                }
                TextView textView2 = this.mUserConsentText2;
                if (textView2 != null) {
                    textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.heading_text_color));
                }
            }
            TextView textView3 = this.mUserConsentText1;
            if (textView3 != null) {
                zECWbFJ(textView3, true);
            }
            TextView textView4 = this.mUserConsentText1hindi;
            if (textView4 != null) {
                zECWbFJ(textView4, true);
            }
            TextView textView5 = this.mUserConsentText2;
            if (textView5 != null) {
                zECWbFJ(textView5, false);
            }
            TextView textView6 = this.mUserConsentText2hindi;
            if (textView6 != null) {
                zECWbFJ(textView6, false);
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            TextView textView7 = this.mUserConsentText1;
            if (textView7 != null) {
                textView7.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.heading_text_color));
            }
            TextView textView8 = this.mUserConsentText2;
            if (textView8 != null) {
                textView8.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.home_tag_color));
            }
        }
        TextView textView9 = this.mUserConsentText1;
        if (textView9 != null) {
            zECWbFJ(textView9, false);
        }
        TextView textView10 = this.mUserConsentText1hindi;
        if (textView10 != null) {
            zECWbFJ(textView10, false);
        }
        TextView textView11 = this.mUserConsentText2;
        if (textView11 != null) {
            zECWbFJ(textView11, true);
        }
        TextView textView12 = this.mUserConsentText2hindi;
        if (textView12 != null) {
            zECWbFJ(textView12, true);
        }
    }

    public final void oBgel() {
        try {
            if (getContext() != null) {
                p601tl.LNd998w.zPJpxWz(getContext(), "Fraud_Remote_Share", "Screen_opened", null, null, "Fraud_Blocker_Screen", "home");
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.security_alert_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        wPmIc();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("InstalledAppList")) {
            Bundle arguments2 = getArguments();
            Serializable serializable = arguments2 != null ? arguments2.getSerializable("InstalledAppList") : null;
            if (serializable != null && (serializable instanceof ArrayList)) {
                this.installedAppList = (ArrayList) serializable;
            }
        }
        kizXFy(this.installedAppList);
        oBgel();
        tGEOvI2();
    }

    public final void tGEOvI2() {
        TextView textView = this.mTextViewProceed;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: Gg.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bv3FS.zQo6G(this.njNibPNp, view);
                }
            });
        }
        RadioButton radioButton = this.option1rb;
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Gg.GU39Hcg
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    Bv3FS.yhZm6(this.njNibPNp, compoundButton, z10);
                }
            });
        }
        RadioButton radioButton2 = this.option2rb;
        if (radioButton2 != null) {
            radioButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Gg.HicDZW
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    Bv3FS.ncaY0ovd(this.njNibPNp, compoundButton, z10);
                }
            });
        }
    }

    public final void zECWbFJ(TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (z10) {
            textView.setTypeface(textView.getTypeface(), 1);
        } else {
            textView.setTypeface(null, 0);
        }
    }
}
