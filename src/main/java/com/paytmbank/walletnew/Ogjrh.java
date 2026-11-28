package com.paytmbank.walletnew;

import android.content.Context;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ogjrh {
    public static final Ogjrh eszJ2B0a = new Ogjrh();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[U080F.values().length];
            try {
                iArr[U080F.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U080F.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U080F.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Q1tGL.values().length];
            try {
                iArr2[Q1tGL.SUCCESS_INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Q1tGL.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Q1tGL.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Q1tGL.FULLFILMENT_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final void aXYSYCVY(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final void dUI84(TextView textView, U080F u080f) {
        int i10 = u080f == null ? -1 : MY3jR.eszJ2B0a[u080f.ordinal()];
        if (i10 == 1) {
            if (textView != null) {
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), GOEop.color_101010));
            }
            if (textView != null) {
                Context context = textView.getContext();
                textView.setText(context != null ? context.getString(KOcix7AQ.am_automatic_subscription_actice) : null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (textView != null) {
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), GOEop.color_ff9d00));
            }
            if (textView != null) {
                Context context2 = textView.getContext();
                textView.setText(context2 != null ? context2.getString(KOcix7AQ.am_automatic_subscription_pending) : null);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (textView != null) {
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), GOEop.color_101010));
            }
            if (textView != null) {
                Context context3 = textView.getContext();
                textView.setText(context3 != null ? context3.getString(KOcix7AQ.am_automatic_subscription_actice) : null);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), GOEop.color_101010));
        }
        if (textView != null) {
            Context context4 = textView.getContext();
            textView.setText(context4 != null ? context4.getString(KOcix7AQ.am_automatic_subscription_failed) : null);
        }
    }

    public static final void eLbhX59K(ImageView imageView, Q1tGL q1tGL) {
        int i10 = q1tGL == null ? -1 : MY3jR.aXYSYCVY[q1tGL.ordinal()];
        if (i10 == 1) {
            if (imageView != null) {
                imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), VxC6IxVA.add_money_ic_success));
            }
        } else if (i10 == 2) {
            if (imageView != null) {
                imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), VxC6IxVA.uam_gv_ic_failed_white));
            }
        } else if (i10 == 3 || i10 == 4) {
            if (imageView != null) {
                imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), VxC6IxVA.uam_gv_pending_white));
            }
        } else if (imageView != null) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), VxC6IxVA.uam_gv_ic_failed_white));
        }
    }

    public static final void eszJ2B0a(View view, Q1tGL q1tGL) {
        int i10 = q1tGL == null ? -1 : MY3jR.aXYSYCVY[q1tGL.ordinal()];
        if (i10 == 1) {
            if (view != null) {
                view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), GOEop.color_21c17a));
            }
        } else if (i10 == 2) {
            if (view != null) {
                view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), GOEop.color_fd5154));
            }
        } else if (i10 == 3 || i10 == 4) {
            if (view != null) {
                view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), GOEop.color_ffa400));
            }
        } else if (view != null) {
            view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), GOEop.color_fd5154));
        }
    }

    public static final void ivfTYNl(TextView textView, U080F u080f, SubscriptionDetail subscriptionDetail) {
        String string;
        int i10 = u080f == null ? -1 : MY3jR.eszJ2B0a[u080f.ordinal()];
        String str = null;
        str = null;
        if (i10 == 1) {
            if (textView != null) {
                Context context = textView.getContext();
                if (context != null && (string = context.getString(KOcix7AQ.am_automatic_subscription_success_body)) != null) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(subscriptionDetail != null ? subscriptionDetail.getMaxAmount() : null), String.valueOf(subscriptionDetail != null ? subscriptionDetail.getMinBalance() : null)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                textView.setText(Html.fromHtml(str, 0));
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (textView != null) {
                textView.setText("");
            }
        } else if (i10 == 3 && textView != null) {
            Context context2 = textView.getContext();
            textView.setText(context2 != null ? context2.getString(KOcix7AQ.am_please_try_again) : null);
        }
    }

    public static final void osx7Pl0E(TextView textView, Q1tGL q1tGL) {
        int i10 = q1tGL == null ? -1 : MY3jR.aXYSYCVY[q1tGL.ordinal()];
        if (i10 == 1) {
            if (textView != null) {
                Context context = textView.getContext();
                textView.setText(context != null ? context.getString(KOcix7AQ.money_added_successful) : null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (textView != null) {
                Context context2 = textView.getContext();
                textView.setText(context2 != null ? context2.getString(KOcix7AQ.money_added_failed) : null);
                return;
            }
            return;
        }
        if (i10 == 3 || i10 == 4) {
            if (textView != null) {
                Context context3 = textView.getContext();
                textView.setText(context3 != null ? context3.getString(KOcix7AQ.money_added_pending) : null);
                return;
            }
            return;
        }
        if (textView != null) {
            Context context4 = textView.getContext();
            textView.setText(context4 != null ? context4.getString(KOcix7AQ.money_added_failed) : null);
        }
    }

    public static final void zDWsfFRp(TextView textView, U080F u080f) {
        int i10 = u080f == null ? -1 : MY3jR.eszJ2B0a[u080f.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (textView != null) {
                Context context = textView.getContext();
                textView.setText(context != null ? context.getString(KOcix7AQ.am_view_details) : null);
                return;
            }
            return;
        }
        if (i10 == 3 && textView != null) {
            Context context2 = textView.getContext();
            textView.setText(context2 != null ? context2.getString(KOcix7AQ.am_setup_automatic_subscription) : null);
        }
    }
}
