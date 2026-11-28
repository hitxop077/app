package com.paytmbank.upgradeKyc.fragment;

import S8.SFMiYa;
import S8.U080F;
import S8.VI3TfJlk;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.upgradeKyc.activity.KYCNavigationActivity;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/upgradeKyc/fragment/KycExpiredBottomSheet;", "Lsd/W7Cnq5;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "openKYCFlow", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycExpiredBottomSheet extends W7Cnq5 implements View.OnClickListener {
    private final void openKYCFlow() {
        Intent intent = new Intent(getActivity(), (Class<?>) KYCNavigationActivity.class);
        intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 8);
        startActivity(intent);
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        if (v10 != null && v10.getId() == SFMiYa.complete_kyc_now_btn) {
            openKYCFlow();
        } else {
            if (v10 == null || v10.getId() != SFMiYa.cross_iv) {
                return;
            }
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(U080F.kyc_expired_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((Button) view.findViewById(SFMiYa.complete_kyc_now_btn)).setOnClickListener(this);
        ((ImageView) view.findViewById(SFMiYa.cross_iv)).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(SFMiYa.your_kyc_expired_tv);
        TextView textView2 = (TextView) view.findViewById(SFMiYa.rbi_guideline_tv);
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isDestroyed()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                FragmentActivity activity2 = getActivity();
                Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isFinishing()) : null;
                Intrinsics.checkNotNull(boolValueOf2);
                if (!boolValueOf2.booleanValue()) {
                    FragmentActivity activity3 = getActivity();
                    if ((activity3 != null ? activity3.getApplicationContext() : null) != null) {
                        KycSharedPrefs kycSharedPrefs = KycSharedPrefs.INSTANCE;
                        FragmentActivity activity4 = getActivity();
                        Context applicationContext = activity4 != null ? activity4.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext);
                        String keyKycExpiryDate = kycSharedPrefs.getKeyKycExpiryDate(applicationContext);
                        if (TextUtils.isEmpty(keyKycExpiryDate)) {
                            return;
                        }
                        FragmentActivity activity5 = getActivity();
                        Context applicationContext2 = activity5 != null ? activity5.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext2);
                        if (kycSharedPrefs.getIsKycExpired(applicationContext2) == 0) {
                            FragmentActivity activity6 = getActivity();
                            Intrinsics.checkNotNull(activity6);
                            String kYCType = kycSharedPrefs.getKYCType(activity6);
                            if (kYCType != null && StringsKt.equals(kYCType, "otp", true)) {
                                String string = getString(VI3TfJlk.your_kyc_will_expire_on, keyKycExpiryDate);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                textView.setVisibility(0);
                                textView.setText(string);
                                return;
                            }
                        }
                        FragmentActivity activity7 = getActivity();
                        Context applicationContext3 = activity7 != null ? activity7.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext3);
                        if (kycSharedPrefs.getIsKycExpired(applicationContext3) == 1) {
                            FragmentActivity activity8 = getActivity();
                            Intrinsics.checkNotNull(activity8);
                            String expiryType = kycSharedPrefs.getExpiryType(activity8);
                            if (expiryType != null && StringsKt.equals(expiryType, "EKYC_OTP", true)) {
                                String string2 = getString(VI3TfJlk.wallet_expired_on, keyKycExpiryDate);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                textView.setVisibility(0);
                                textView.setText(string2);
                                return;
                            }
                        }
                        FragmentActivity activity9 = getActivity();
                        Context applicationContext4 = activity9 != null ? activity9.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext4);
                        if (kycSharedPrefs.getIsKycExpired(applicationContext4) == 1) {
                            FragmentActivity activity10 = getActivity();
                            Intrinsics.checkNotNull(activity10);
                            String expiryType2 = kycSharedPrefs.getExpiryType(activity10);
                            if (expiryType2 != null && StringsKt.equals(expiryType2, "MIN_KYC", true)) {
                                String string3 = getString(VI3TfJlk.add_money_unable, keyKycExpiryDate);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                textView.setVisibility(0);
                                textView.setText(string3);
                                textView2.setText(getString(VI3TfJlk.min_kyc_expired_body));
                                return;
                            }
                        }
                        FragmentActivity activity11 = getActivity();
                        Context applicationContext5 = activity11 != null ? activity11.getApplicationContext() : null;
                        Intrinsics.checkNotNull(applicationContext5);
                        if (kycSharedPrefs.getIsKycExpired(applicationContext5) == 0) {
                            FragmentActivity activity12 = getActivity();
                            Intrinsics.checkNotNull(activity12);
                            if (kycSharedPrefs.getIsMinKyc(activity12)) {
                                String string4 = getString(VI3TfJlk.add_money_unable, keyKycExpiryDate);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                textView.setVisibility(0);
                                textView.setText(string4);
                                textView2.setText(getString(VI3TfJlk.min_kyc_expiring_soon));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
        textView.setVisibility(8);
    }
}
