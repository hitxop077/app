package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/paytmbank/walletnew/I1KGSb0S;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "b", "", "njNibPNp", "I", "passbookType", "Landroid/widget/RelativeLayout;", "vo5p9AUA", "Landroid/widget/RelativeLayout;", "rl_manage_toll_tags", "gmzPK", "rl_download_statement_toll_tags", "Landroid/view/View$OnClickListener;", "zYD7SXW6", "Landroid/view/View$OnClickListener;", "onCTAViewClicked", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I1KGSb0S extends Fragment {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RelativeLayout rl_download_statement_toll_tags;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int passbookType;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RelativeLayout rl_manage_toll_tags;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public View.OnClickListener onCTAViewClicked;

    public I1KGSb0S() {
        super(UpCEL.wallet_fragment_subwallet_cta);
        this.passbookType = -1;
        this.onCTAViewClicked = new View.OnClickListener() { // from class: com.paytmbank.walletnew.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                I1KGSb0S.ekiPo(this.njNibPNp, view);
            }
        };
    }

    public static final void ekiPo(I1KGSb0S i1KGSb0S, View view) {
        RelativeLayout relativeLayout = i1KGSb0S.rl_manage_toll_tags;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_manage_toll_tags");
            relativeLayout = null;
        }
        if (Intrinsics.areEqual(view, relativeLayout)) {
            i1KGSb0S.a();
            i1KGSb0S.b();
            return;
        }
        RelativeLayout relativeLayout3 = i1KGSb0S.rl_download_statement_toll_tags;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_download_statement_toll_tags");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        if (Intrinsics.areEqual(view, relativeLayout2)) {
            Intent intent = new Intent(view.getContext(), (Class<?>) StatementDownloadActivity.class);
            intent.putExtra("header_title", i1KGSb0S.getString(KOcix7AQ.wallet_assbook_fastag_download_statement));
            intent.putExtra("CallingFragment", StatementDownloadActivity.TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT);
            i1KGSb0S.startActivityForResult(intent, 131);
        }
    }

    public final void a(View view) {
        LinearLayout linearLayout;
        if (this.passbookType == PassbookType.TOLL.getValue() && (linearLayout = (LinearLayout) view.findViewById(IN53Wicu.tollCTALayout)) != null) {
            linearLayout.setVisibility(0);
        }
        this.rl_manage_toll_tags = (RelativeLayout) view.findViewById(IN53Wicu.rl_manage_toll_tags);
        this.rl_download_statement_toll_tags = (RelativeLayout) view.findViewById(IN53Wicu.rl_download_statement_toll_tags);
        RelativeLayout relativeLayout = this.rl_manage_toll_tags;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_manage_toll_tags");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(this.onCTAViewClicked);
        RelativeLayout relativeLayout3 = this.rl_download_statement_toll_tags;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rl_download_statement_toll_tags");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.setOnClickListener(this.onCTAViewClicked);
    }

    public final void b() {
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(CJRConstants.PASS_MANAGE_FASTAG_DEEPLINK_KEY);
        if (TextUtils.isEmpty(stringFromGTM)) {
            return;
        }
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        implListener.fireDeeplink(stringFromGTM, (Activity) context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_type)) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.Int");
        this.passbookType = ((Integer) serializable).intValue();
        a(view);
    }

    public final void a() {
        HashMap map = new HashMap();
        map.put("event_category", "wallet_passbook_toll");
        map.put("event_action", "manage_toll_tags_clicked");
        map.put("screenName", "passbook screen");
        map.put("vertical_name", "WALLET");
        PassbookHelper.getImplListener().sendCustomEventWithMap("custom_event", map, getContext());
    }
}
