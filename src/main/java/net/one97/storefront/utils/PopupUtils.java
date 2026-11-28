package net.one97.storefront.utils;

import androidx.fragment.app.FragmentActivity;
import net.one97.storefront.view.fragment.CustomDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class PopupUtils {

    /* JADX INFO: compiled from: Obfuscated */
    public static class DialogDataModel {
        private String cancelButton;
        private ICancelListener cancelListener;
        private String content;
        private String okButton;
        private IOkListener okListener;
        private String title;

        public String getCancelButton() {
            return this.cancelButton;
        }

        public ICancelListener getCancelListener() {
            return this.cancelListener;
        }

        public String getContent() {
            return this.content;
        }

        public String getOkButton() {
            return this.okButton;
        }

        public IOkListener getOkListener() {
            return this.okListener;
        }

        public String getTitle() {
            return this.title;
        }

        public void setCancelButton(String str) {
            this.cancelButton = str;
        }

        public void setCancelListener(ICancelListener iCancelListener) {
            this.cancelListener = iCancelListener;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setOkButton(String str) {
            this.okButton = str;
        }

        public void setOkListener(IOkListener iOkListener) {
            this.okListener = iOkListener;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ICancelListener {
        void onCancelClick();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface IOkListener {
        void onOkClick();
    }

    public static /* synthetic */ void aXYSYCVY(IOkListener iOkListener, CustomDialogFragment customDialogFragment) {
        iOkListener.onOkClick();
        dismiss(customDialogFragment);
    }

    private static void dismiss(CustomDialogFragment customDialogFragment) {
        customDialogFragment.dismissAllowingStateLoss();
    }

    public static /* synthetic */ void eszJ2B0a(ICancelListener iCancelListener, CustomDialogFragment customDialogFragment) {
        iCancelListener.onCancelClick();
        dismiss(customDialogFragment);
    }

    private static DialogDataModel getDataModel(String str, String str2, String str3, String str4, ICancelListener iCancelListener, IOkListener iOkListener) {
        DialogDataModel dialogDataModel = new DialogDataModel();
        dialogDataModel.setTitle(str);
        dialogDataModel.setContent(str2);
        dialogDataModel.setCancelButton(str3);
        dialogDataModel.setOkButton(str4);
        dialogDataModel.setCancelListener(iCancelListener);
        dialogDataModel.setOkListener(iOkListener);
        return dialogDataModel;
    }

    public static void showPopup(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, final ICancelListener iCancelListener, final IOkListener iOkListener) {
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentActivity.getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.oZ7qYn(null);
        final CustomDialogFragment customDialogFragment = new CustomDialogFragment();
        customDialogFragment.setCancelable(false);
        customDialogFragment.setDataModel(getDataModel(str, str2, str3, str4, new ICancelListener() { // from class: net.one97.storefront.utils.AfGFIA
            @Override // net.one97.storefront.utils.PopupUtils.ICancelListener
            public final void onCancelClick() {
                PopupUtils.eszJ2B0a(iCancelListener, customDialogFragment);
            }
        }, new IOkListener() { // from class: net.one97.storefront.utils.RNKsLmd
            @Override // net.one97.storefront.utils.PopupUtils.IOkListener
            public final void onOkClick() {
                PopupUtils.aXYSYCVY(iOkListener, customDialogFragment);
            }
        }));
        customDialogFragment.show(uvR31TdRtsRj, "dialog");
    }
}
