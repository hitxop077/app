package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.volley.Request;
import com.paytm.network.CJRCommonNetworkCall;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DialogUtility {
    private static final String LOG_TAG = "DialogUtility";
    private static final String TAG = "DialogUtility";

    private static void applyProgressDialogColors(View view, int i10, int i11) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i11);
            return;
        }
        if (view.getId() == 16908290 || view.getId() == 16908331) {
            view.setBackgroundColor(i10);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                applyProgressDialogColors(viewGroup.getChildAt(i12), i10, i11);
            }
        }
    }

    public static void applyProgressDialogTheme(ProgressDialog progressDialog) {
        if (progressDialog == null) {
            return;
        }
        Context contextWrapWithTheme = SdkThemeUtils.wrapWithTheme(progressDialog.getContext());
        int iColor = SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.surface1, R.color.pg_surface_1);
        int iColor2 = SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong);
        Window window = progressDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(iColor));
            View decorView = window.getDecorView();
            if (decorView != null) {
                applyProgressDialogColors(decorView, iColor, iColor2);
            }
        }
        TextView textView = (TextView) progressDialog.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextColor(iColor2);
        }
        TextView textView2 = (TextView) progressDialog.findViewById(android.R.id.title);
        if (textView2 != null) {
            textView2.setTextColor(iColor2);
        }
    }

    public static ProgressDialog createProgressDialog(Context context) {
        if (context == null) {
            return null;
        }
        return new ProgressDialog(SdkThemeUtils.wrapWithTheme(context));
    }

    public static int getDialogWidth(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return (int) (rect.width() * 0.85f);
    }

    public static void showDialog(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        try {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
            mY3jR.setTitle(str);
            mY3jR.osx7Pl0E(str2);
            mY3jR.qLLw0g(context.getString(R.string.pg_ok), onClickListener);
            mY3jR.uYRSwDm();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showErrorInstrumentDialog(String str, String str2, Context context) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.dialog_lyt_error_instrument);
        ((TextView) dialog.findViewById(R.id.txt_title)).setText(str);
        ((TextView) dialog.findViewById(R.id.txt_desc)).setText(str2);
        dialog.findViewById(R.id.btn_okey).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        try {
            dialog.show();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showNetworkDialog(final Request<Object> request, final Context context) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getResources().getString(R.string.pg_no_connection));
        builder.setMessage(context.getResources().getString(R.string.pg_no_internet));
        builder.setPositiveButton(context.getResources().getString(R.string.pg_network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.cancel();
                if (NetworkUrlUtils.isNetworkAvailable(context)) {
                    VolleyRequestQueue.getInstance(context).getRequestQueue().add(request);
                } else {
                    DialogUtility.showNetworkDialog((Request<Object>) request, context);
                }
            }
        });
        try {
            builder.show();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showNoInternetDialog(Context context, final DialogInterface.OnClickListener onClickListener) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_retry, (ViewGroup) null, false);
            ((TextView) viewInflate.findViewById(R.id.tv_transactionFailed)).setText(context.getResources().getString(R.string.pg_no_connection));
            ((TextView) viewInflate.findViewById(R.id.tv_rejection)).setText(context.getResources().getString(R.string.pg_no_internet));
            viewInflate.findViewById(R.id.v_underline).setVisibility(8);
            viewInflate.findViewById(R.id.tv_retry).setVisibility(8);
            final AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setView(viewInflate).create();
            viewInflate.findViewById(R.id.tv_okGotIt).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(alertDialogCreate, 0);
                }
            });
            if (alertDialogCreate.getWindow() != null) {
                alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            alertDialogCreate.show();
            alertDialogCreate.getWindow().setLayout(getDialogWidth(context), -2);
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static ProgressDialog showProgressDialog(Context context, String str, boolean z10) {
        ProgressDialog progressDialogCreateProgressDialog;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || (progressDialogCreateProgressDialog = createProgressDialog(context)) == null) {
            return null;
        }
        try {
            progressDialogCreateProgressDialog.setProgressStyle(0);
            progressDialogCreateProgressDialog.setMessage(str);
            progressDialogCreateProgressDialog.setCancelable(false);
            progressDialogCreateProgressDialog.setCanceledOnTouchOutside(z10);
            progressDialogCreateProgressDialog.show();
            applyProgressDialogTheme(progressDialogCreateProgressDialog);
            return progressDialogCreateProgressDialog;
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "Error showing progress dialog");
            LogUtility.printStackTrace(TAG, e10);
            return null;
        }
    }

    public static void showTwoButtonDialog(Context context, String str, String str2, String str3, String str4, final SetOnAlertButtonListeners setOnAlertButtonListeners) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        try {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
            if (!TextUtils.isEmpty(str)) {
                mY3jR.setTitle(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                mY3jR.osx7Pl0E(str2);
            }
            mY3jR.qLLw0g(str3, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                    setOnAlertButtonListeners.onPositiveClicked();
                }
            });
            mY3jR.dUI84(str4, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                    setOnAlertButtonListeners.onNegativeClicked();
                }
            });
            mY3jR.uYRSwDm();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showTwoButtonDialogNew(Context context, String str, String str2, String str3, String str4, final SetOnAlertButtonListeners setOnAlertButtonListeners) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_back_press, (ViewGroup) null, false);
            final androidx.appcompat.app.AAnYcst aAnYcstCreate = new androidx.appcompat.app.AAnYcst.MY3jR(context).setView(viewInflate).create();
            TextView textView = (TextView) viewInflate.findViewById(R.id.tv_backPressTitle);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_backPressMsg);
            int i10 = R.id.tv_yes;
            TextView textView3 = (TextView) viewInflate.findViewById(i10);
            int i11 = R.id.tv_no;
            TextView textView4 = (TextView) viewInflate.findViewById(i11);
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
                textView.setVisibility(0);
            }
            if (TextUtils.isEmpty(str2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(str2);
                textView2.setVisibility(0);
            }
            if (!TextUtils.isEmpty(str3)) {
                textView3.setText(str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                textView4.setText(str4);
            }
            viewInflate.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    setOnAlertButtonListeners.onPositiveClicked();
                    aAnYcstCreate.dismiss();
                }
            });
            viewInflate.findViewById(i11).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    setOnAlertButtonListeners.onNegativeClicked();
                    aAnYcstCreate.dismiss();
                }
            });
            aAnYcstCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            aAnYcstCreate.getWindow().setLayout((int) (((double) Resources.getSystem().getDisplayMetrics().widthPixels) * 0.7d), -2);
            if (aAnYcstCreate.isShowing()) {
                return;
            }
            aAnYcstCreate.show();
        } catch (WindowManager.BadTokenException | NullPointerException unused) {
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing twoButtonDialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showDialog(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        try {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
            mY3jR.setTitle(str);
            mY3jR.osx7Pl0E(str2);
            mY3jR.qLLw0g(context.getString(R.string.pg_ok), onClickListener);
            mY3jR.rjljd6i(onDismissListener);
            mY3jR.uYRSwDm();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void showNetworkDialog(final CJRCommonNetworkCall cJRCommonNetworkCall, final Context context) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getResources().getString(R.string.pg_no_connection));
        builder.setMessage(context.getResources().getString(R.string.pg_no_internet));
        builder.setPositiveButton(context.getResources().getString(R.string.pg_network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.cancel();
                if (NetworkUrlUtils.isNetworkAvailable(context)) {
                    cJRCommonNetworkCall.performNetworkRequest();
                } else {
                    DialogUtility.showNetworkDialog(cJRCommonNetworkCall, context);
                }
            }
        });
        try {
            builder.show();
        } catch (Exception e10) {
            LogUtility.e(LOG_TAG, "error showing dialog");
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static ProgressDialog showProgressDialog(Context context, String str) {
        return showProgressDialog(context, str, false);
    }

    public static androidx.appcompat.app.AAnYcst showDialog(Context context, String str, final DialogInterface.OnClickListener onClickListener) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing()) {
                try {
                    androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_retry, (ViewGroup) null, false);
                    mY3jR.setView(viewInflate);
                    mY3jR.aXYSYCVY(false);
                    ((TextView) viewInflate.findViewById(R.id.tv_rejection)).setText(str);
                    viewInflate.findViewById(R.id.tv_transactionFailed).setVisibility(8);
                    viewInflate.findViewById(R.id.tv_retry).setVisibility(8);
                    viewInflate.findViewById(R.id.v_underline).setVisibility(8);
                    View viewFindViewById = viewInflate.findViewById(R.id.tv_okGotIt);
                    final androidx.appcompat.app.AAnYcst aAnYcstUYRSwDm = mY3jR.uYRSwDm();
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.DialogUtility.6
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            aAnYcstUYRSwDm.dismiss();
                            DialogInterface.OnClickListener onClickListener2 = onClickListener;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(aAnYcstUYRSwDm, 1);
                            }
                        }
                    });
                    try {
                        aAnYcstUYRSwDm.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        aAnYcstUYRSwDm.getWindow().setLayout((int) (((double) Resources.getSystem().getDisplayMetrics().widthPixels) * 0.7d), -2);
                        return aAnYcstUYRSwDm;
                    } catch (NullPointerException unused) {
                        return aAnYcstUYRSwDm;
                    }
                } catch (Exception e10) {
                    LogUtility.e(LOG_TAG, "error showing dialog");
                    LogUtility.printStackTrace(TAG, e10);
                    if (context != null) {
                        ViewKeyboardUtils.hideKeyboard(activity);
                    }
                }
            }
        }
        return null;
    }
}
