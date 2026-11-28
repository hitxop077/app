package G8;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.paymentsBank.utils.PBUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000  2\u00060\u0001j\u0002`\u0002:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"LG8/CadWAic;", "Lsd/HicDZW;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "LG8/CadWAic$MY3jR;", "njNibPNp", "LG8/CadWAic$MY3jR;", "ekiPo", "()LG8/CadWAic$MY3jR;", "catQJwg", "(LG8/CadWAic$MY3jR;)V", "bankSomethingWrongListener", "vo5p9AUA", "AAnYcst", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CadWAic extends p562sd.HicDZW {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR bankSomethingWrongListener;

    /* JADX INFO: renamed from: G8.CadWAic$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CadWAic eszJ2B0a(String errorMsg, String str) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            Bundle bundle = new Bundle();
            bundle.putString("errorMsg", errorMsg);
            bundle.putString("errorTitle", str);
            CadWAic cadWAic = new CadWAic();
            cadWAic.setArguments(bundle);
            return cadWAic;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();

        void d();
    }

    public static final void fNlKEW8(CadWAic cadWAic, View view) {
        cadWAic.ekiPo().d();
    }

    public static final void k1LND7E1(CadWAic cadWAic, View view) {
        cadWAic.ekiPo().a();
    }

    public final void a(View view) {
        String string;
        String string2;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null && (string2 = arguments.getString("errorMsg")) != null) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(O0DWnU.tvErrorDetail);
                if (string2.length() == 0 || PBUtils.INSTANCE.isHtml(string2)) {
                    string2 = getString(YcaGN.some_went_wrong);
                }
                appCompatTextView.setText(string2);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("errorTitle")) != null) {
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(O0DWnU.tvErrorTitle);
                if (string.length() == 0 || PBUtils.INSTANCE.isHtml(string)) {
                    string = getString(YcaGN.pb_pdc_something_went_wrong);
                }
                appCompatTextView2.setText(string);
            }
        }
        ((AppCompatButton) view.findViewById(O0DWnU.btnBankTryAgain)).setOnClickListener(new View.OnClickListener() { // from class: G8.XaeRKn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CadWAic.fNlKEW8(this.njNibPNp, view2);
            }
        });
        ((AppCompatImageView) view.findViewById(O0DWnU.ivBack)).setOnClickListener(new View.OnClickListener() { // from class: G8.F2eIDhA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CadWAic.k1LND7E1(this.njNibPNp, view2);
            }
        });
    }

    public final void catQJwg(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.bankSomethingWrongListener = mY3jR;
    }

    public final MY3jR ekiPo() {
        MY3jR mY3jR = this.bankSomethingWrongListener;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bankSomethingWrongListener");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        catQJwg((MY3jR) context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(QLaNltKD.fragment_bank_something_went_wrong, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a(view);
    }
}
