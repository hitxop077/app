package net.one97.storefront.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.color.model.SFBorderColor;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b?\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b#\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\t2\u0006\u0010]\u001a\u00020^J(\u0010_\u001a\u0004\u0018\u00010Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010`\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\t2\u0006\u0010a\u001a\u00020\tJ8\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\u0006\u0010Z\u001a\u00020[2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010g2\n\b\u0002\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010i\u001a\u00020jH\u0007J6\u0010k\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\u0006\u0010i\u001a\u00020j2\b\b\u0002\u0010l\u001a\u00020\t2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010nJ>\u0010o\u001a\u00020c2\u0006\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020q2\b\u0010s\u001a\u0004\u0018\u00010t2\b\u0010u\u001a\u0004\u0018\u00010t2\b\u0010v\u001a\u0004\u0018\u00010t2\b\u0010w\u001a\u0004\u0018\u00010tJP\u0010k\u001a\u00020q2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\u0006\u0010i\u001a\u00020x2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020t2\u0006\u0010v\u001a\u00020t2\u0006\u0010w\u001a\u00020t2\u0006\u0010y\u001a\u00020\t2\u0006\u0010r\u001a\u00020qJ\u0018\u0010z\u001a\u0004\u0018\u00010Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\tJ0\u0010{\u001a\u00020c2\u0006\u0010|\u001a\u00020\u00192\u0006\u0010}\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\b\u0010f\u001a\u0004\u0018\u00010gJ8\u0010\u007f\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\b\u0010i\u001a\u0004\u0018\u00010j2\b\b\u0002\u0010l\u001a\u00020\t2\b\u0010m\u001a\u0004\u0018\u00010nH\u0007J\u0011\u0010\u0080\u0001\u001a\u00020q2\b\u0010d\u001a\u0004\u0018\u00010eJ\u0014\u0010\u0081\u0001\u001a\u00030\u0082\u00012\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001J\u0013\u0010\u0085\u0001\u001a\u00030\u0082\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005J/\u0010\u0087\u0001\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\b\u0010i\u001a\u0004\u0018\u00010j2\b\b\u0002\u0010l\u001a\u00020\tH\u0007J \u0010\u007f\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\u0006\u0010i\u001a\u00020xJ)\u0010\u0088\u0001\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\u0006\u0010Z\u001a\u00020[2\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0006\u0010]\u001a\u00020^J\u001f\u0010\u008b\u0001\u001a\u0004\u0018\u00010Y2\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\b\u0002\u0010Z\u001a\u00020[H\u0007J/\u0010\u008e\u0001\u001a\u00020c2\u0006\u0010~\u001a\u00020g2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010a\u001a\u00020\tJ+\u0010\u008e\u0001\u001a\u00020c2\u0006\u0010~\u001a\u00020g2\u0007\u0010\u008f\u0001\u001a\u00020\t2\u0007\u0010\u0090\u0001\u001a\u00020\t2\b\b\u0002\u0010a\u001a\u00020\tJ\u0011\u0010\u0091\u0001\u001a\u00020\u000b2\b\u0010d\u001a\u0004\u0018\u00010gJ<\u0010\u0092\u0001\u001a\u00020c2\u0007\u0010\u0083\u0001\u001a\u00020j2\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0094\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0019J<\u0010\u0097\u0001\u001a\u00020c2\u0007\u0010\u0083\u0001\u001a\u00020j2\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0094\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0019J\u001a\u0010\u0098\u0001\u001a\u00020c2\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020qJ4\u0010\u009c\u0001\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0019¢\u0006\u0003\u0010\u009e\u0001J5\u0010\u009f\u0001\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[2\u0007\u0010 \u0001\u001a\u00020Y2\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0019¢\u0006\u0003\u0010¡\u0001J\u001e\u0010¢\u0001\u001a\u0005\u0018\u00010£\u00012\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Z\u001a\u00020[H\u0007J\u001e\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[J.\u0010¥\u0001\u001a\u00020c2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\t\b\u0002\u0010¦\u0001\u001a\u00020\tJA\u0010¥\u0001\u001a\u00020c2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00192\t\b\u0002\u0010¦\u0001\u001a\u00020\t¢\u0006\u0003\u0010§\u0001JN\u0010¥\u0001\u001a\u00020c2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\u000b\b\u0002\u0010¨\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u00192\t\b\u0002\u0010¦\u0001\u001a\u00020\t¢\u0006\u0003\u0010ª\u0001J\u0081\u0001\u0010¥\u0001\u001a\u00020c2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\u000b\b\u0002\u0010«\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\t2\u000b\b\u0002\u0010¯\u0001\u001a\u0004\u0018\u00010\t2\t\b\u0002\u0010¦\u0001\u001a\u00020\t¢\u0006\u0003\u0010°\u0001JR\u0010¥\u0001\u001a\u00020c2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010~\u001a\u00020j2\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00192\u0006\u0010a\u001a\u00020\t2\u0007\u0010¯\u0001\u001a\u00020\t2\t\b\u0002\u0010¦\u0001\u001a\u00020\t¢\u0006\u0003\u0010±\u0001J6\u0010²\u0001\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020j2\u0007\u0010´\u0001\u001a\u00020j2\u0007\u0010µ\u0001\u001a\u00020\t2\u0007\u0010¶\u0001\u001a\u00020\u00052\t\b\u0002\u0010·\u0001\u001a\u00020\tJ\u0010\u0010¸\u0001\u001a\u00020\u000b2\u0007\u0010¹\u0001\u001a\u00020\tJ\u0018\u0010º\u0001\u001a\u00020c2\u0006\u0010d\u001a\u00020g2\u0007\u0010»\u0001\u001a\u00020\tJ\u0013\u0010¼\u0001\u001a\u00020q2\b\u0010d\u001a\u0004\u0018\u00010eH\u0007J\u0015\u0010½\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010d\u001a\u0004\u0018\u00010eH\u0007J\u0015\u0010¾\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010d\u001a\u0004\u0018\u00010eH\u0007J\u001e\u0010¿\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010d\u001a\u0004\u0018\u00010e2\u0007\u0010À\u0001\u001a\u00020\u0005H\u0003J\u001e\u0010Á\u0001\u001a\u0004\u0018\u00010^2\u0006\u0010Z\u001a\u00020[2\t\u0010Â\u0001\u001a\u0004\u0018\u00010nH\u0007J,\u0010Ã\u0001\u001a\u00020c2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0006\u0010~\u001a\u00020j2\u0006\u0010Z\u001a\u00020[2\u0007\u0010Å\u0001\u001a\u00020\tJ4\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010Ç\u00012\u000e\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010Ç\u00012\t\b\u0002\u0010É\u0001\u001a\u00020\t2\t\b\u0002\u0010Ê\u0001\u001a\u00020\tJ3\u0010Ë\u0001\u001a\u0005\u0018\u00010£\u00012\u0010\u0010Ì\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010Í\u00012\u0007\u0010Î\u0001\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020[¢\u0006\u0003\u0010Ï\u0001J\u001b\u0010Ð\u0001\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020j2\u0007\u0010´\u0001\u001a\u00020jH\u0007J-\u0010Ñ\u0001\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020j2\u0007\u0010Ò\u0001\u001a\u00020j2\u0007\u0010Ó\u0001\u001a\u00020\t2\u0007\u0010Ô\u0001\u001a\u00020\tH\u0007J\u0010\u0010Õ\u0001\u001a\u00020\t2\u0007\u0010¶\u0001\u001a\u00020\u0005JV\u0010Ö\u0001\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\t\b\u0002\u0010×\u0001\u001a\u00020\t2\t\b\u0002\u0010»\u0001\u001a\u00020\t2\t\b\u0002\u0010¯\u0001\u001a\u00020\t2\b\b\u0002\u0010a\u001a\u00020\t2\f\b\u0002\u0010Ø\u0001\u001a\u0005\u0018\u00010£\u00012\f\b\u0002\u0010Ù\u0001\u001a\u0005\u0018\u00010\u0082\u0001J.\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u00012\u0006\u0010Z\u001a\u00020[2\b\u0010Ü\u0001\u001a\u00030Ý\u00012\b\u0010m\u001a\u0004\u0018\u00010nH\u0007¢\u0006\u0003\bÞ\u0001J-\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u00012\u0006\u0010Z\u001a\u00020[2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\t2\b\u0010m\u001a\u0004\u0018\u00010n¢\u0006\u0003\u0010ß\u0001J5\u0010\u008e\u0001\u001a\u00020c2\u0006\u0010~\u001a\u00020g2\b\u0010à\u0001\u001a\u00030á\u00012\b\u0010â\u0001\u001a\u00030ã\u00012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010ä\u0001J\u001a\u0010å\u0001\u001a\u00020c2\b\u0010æ\u0001\u001a\u00030ç\u00012\u0007\u0010è\u0001\u001a\u00020\tJ\u0011\u0010é\u0001\u001a\u00020c2\b\u0010æ\u0001\u001a\u00030ç\u0001J%\u0010ê\u0001\u001a\u00020c2\b\u0010æ\u0001\u001a\u00030ç\u00012\t\u0010ë\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010ì\u0001\u001a\u00020\tJ.\u0010í\u0001\u001a\u00020c2\b\u0010æ\u0001\u001a\u00030ç\u00012\t\u0010ë\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010î\u0001\u001a\u00020\t2\u0007\u0010ï\u0001\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR#\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010 \u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b!\u0010\u001bR\u001b\u0010#\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b$\u0010\u001bR\u001b\u0010&\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0017\u001a\u0004\b'\u0010\u001bR\u001b\u0010)\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0017\u001a\u0004\b*\u0010\u001bR\u001b\u0010,\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0017\u001a\u0004\b-\u0010\u001bR\u001b\u0010/\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0017\u001a\u0004\b0\u0010\u001bR\u001b\u00102\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0017\u001a\u0004\b3\u0010\u001bR\u001b\u00105\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0017\u001a\u0004\b6\u0010\u001bR\u001b\u00108\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0017\u001a\u0004\b9\u0010\u001bR\u001b\u0010;\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0017\u001a\u0004\b<\u0010\u001bR\u001d\u0010>\u001a\u0004\u0018\u00010\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\u0017\u001a\u0004\b?\u0010@R\u001d\u0010B\u001a\u0004\u0018\u00010\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u0017\u001a\u0004\bC\u0010@R\u001b\u0010E\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\u0017\u001a\u0004\bF\u0010\u001bR\u001b\u0010H\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u0017\u001a\u0004\bI\u0010\u001bR\u001b\u0010K\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u0017\u001a\u0004\bL\u0010\u001bR\u001b\u0010N\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\u0017\u001a\u0004\bO\u0010\u001bR\u001b\u0010Q\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\u0017\u001a\u0004\bR\u0010\u001bR\u0014\u0010T\u001a\u00020\u0019X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u001bR\u0014\u0010V\u001a\u00020\u0019X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u001b¨\u0006ð\u0001"}, d2 = {"Lnet/one97/storefront/utils/WidgetUtil;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getTAG", "()Ljava/lang/String;", "SCROLL_REMINDER_PEAKIN_CROSS_EXTRA_WIDTH_DP", "", "PEAKIN_SCROLL_REMINDER_VISIBLE_SLOT_COUNT", "", "defaultBGColor", "getDefaultBGColor", "()I", "defaultBorderColor", "getDefaultBorderColor", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "getResources", "()Landroid/content/res/Resources;", "resources$delegate", "Lkotlin/Lazy;", "widgetVerticalMargin", "", "getWidgetVerticalMargin", "()F", "widgetVerticalMargin$delegate", "widgetLeftMargin", "getWidgetLeftMargin", "widgetLeftMargin$delegate", "widgetRightMargin", "getWidgetRightMargin", "widgetRightMargin$delegate", "titleSubtitleGap", "getTitleSubtitleGap", "titleSubtitleGap$delegate", "itemLeftMargin", "getItemLeftMargin", "itemLeftMargin$delegate", "itemRightMargin", "getItemRightMargin", "itemRightMargin$delegate", "wTopBottomMarginV2", "getWTopBottomMarginV2", "wTopBottomMarginV2$delegate", "wTopBottomNonBorderedNonBannerMarginV2", "getWTopBottomNonBorderedNonBannerMarginV2", "wTopBottomNonBorderedNonBannerMarginV2$delegate", "wLeftRightMarginV2", "getWLeftRightMarginV2", "wLeftRightMarginV2$delegate", "wLeftRightPaddingV2", "getWLeftRightPaddingV2", "wLeftRightPaddingV2$delegate", "wTopBottomPaddingV2", "getWTopBottomPaddingV2", "wTopBottomPaddingV2$delegate", "wTopBottomItemSpacingV2", "getWTopBottomItemSpacingV2", "wTopBottomItemSpacingV2$delegate", "cardCarouselMinHeight", "getCardCarouselMinHeight", "()Ljava/lang/Integer;", "cardCarouselMinHeight$delegate", "cardCarouselMaxHeight", "getCardCarouselMaxHeight", "cardCarouselMaxHeight$delegate", "wLeftRightItemSpacingV2", "getWLeftRightItemSpacingV2", "wLeftRightItemSpacingV2$delegate", "wLeftRightMargin", "getWLeftRightMargin", "wLeftRightMargin$delegate", "wTopBottomMargin", "getWTopBottomMargin", "wTopBottomMargin$delegate", "wTopBottomNonBorderedNonBannerMargin", "getWTopBottomNonBorderedNonBannerMargin", "wTopBottomNonBorderedNonBannerMargin$delegate", "wTopBottomPadding", "getWTopBottomPadding", "wTopBottomPadding$delegate", "titleSizeV2", "getTitleSizeV2", "itemTitleSizeV2", "getItemTitleSizeV2", "setWidgetBackground", "Landroid/graphics/drawable/GradientDrawable;", "context", "Landroid/content/Context;", "bgcolor", "widgetBg", "Landroid/graphics/drawable/Drawable;", "getWidgetBackground", "strokecolor", "strokeWidth", "setContainerBackground", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "title", "Landroid/view/View;", "subtitle", "parentLayout", "Landroid/view/ViewGroup;", "updateContainerBackGround", "defaultWidgetBg", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "adjustGuideLinesForBorder", "isBorderPresent", "", "isVHBorderApplied", "glTop", "Landroidx/constraintlayout/widget/Guideline;", "glBottom", "glStart", "glEnd", "Landroidx/constraintlayout/widget/Group;", "widgetItemVerticalMargin", "setFooterBackground", "getTitleLayoutParam", "leftmargin", "topmargin", "viewGroup", "setBorderColor", "isBgGradientPresent", "getGradientOrientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "layout", "Lnet/one97/storefront/modal/sfcommon/MetaLayout;", "getGradientOrientationAlignment", "alignment", "setBgColorV2", "setUPIWidgetBackground", "upiview", "Landroid/widget/LinearLayout;", "getItemBorderColor", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "updateContainerBackground", "borderColor", "backgroundColor", "getVisibleHeightPercentage", "setWidgetContainerMargin", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setWidgetContainerPadding", "updateWidgetTitleAsV2", "textview", "Landroid/widget/TextView;", "widgetHasStartPadding", "setBgAndRadiusV2", "radius", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/Float;)V", "setTopAndBottomRadius", "gradientDrawable", "(Lnet/one97/storefront/modal/sfcommon/View;Landroid/content/Context;Landroid/graphics/drawable/GradientDrawable;Ljava/lang/Float;)V", "getGradientColorArray", "", "getItemGradientColorArray", "setItemBgAndRadiusV2", "itemBGColor", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/Float;I)V", "topRadius", "bottomRadius", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/Float;Ljava/lang/Float;I)V", "topLeftRadius", "topRightRadius", "bottomRightRadius", "bottomLeftRadius", "strokeColor", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/Float;III)V", "calculateItemWidth", "parentRV", "parent", "percentageWidth", "storefrontUIType", "noOfSubViews", "getRatioForComboStatic", "percentage", "setCornerRadiusInView", "cornerRadius", "checkHeaderAnimationTabVisibility", "getTabVText1", "getTabVText2", "getTabVText", "key", "getFallbackDrawable", "mCustomAction", "updateViewGroupTopBottomMargin", "metaLayout", "defaultTopBottomMargin", "shuffleList", "", "list", "initialIndex", "endIndex", "getIntGradientColorArray", "hexArray", "", "defHex", "([Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)[I", "calculateItemWidthForReco", "calculateScrollReminderPeakinItemWidthPx", "recyclerView", "interItemSpacingPx", "crossExtraWidthPx", "getDefColor", "getCustomBackground", "bgColor", "gradientColorArr", "gradientOrientation", "setCustomForeground", "Landroid/graphics/drawable/RippleDrawable;", "cornerRadiusPx", "", "setCustomForegroundCornerRadiiPx", "(Landroid/content/Context;Ljava/lang/Integer;Lnet/one97/storefront/widgets/callback/CustomAction;)Landroid/graphics/drawable/RippleDrawable;", "bgColorModel", "Lnet/one97/storefront/color/model/SFBgColor;", "borderColorModel", "Lnet/one97/storefront/color/model/SFBorderColor;", "(Landroid/view/View;Lnet/one97/storefront/color/model/SFBgColor;Lnet/one97/storefront/color/model/SFBorderColor;Ljava/lang/Integer;)V", "resetViewTabCtaImageLayout", "imageView", "Landroid/widget/ImageView;", "defaultHeightDp", "applyViewTabBigImageDimensions", "applyViewTabIconSize", "viewTabType", "defaultSizeDp", "applyViewTabIconMarginEnd", "bigImageMarginEndDp", "defaultMarginEndDp", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetUtil {
    private static final double PEAKIN_SCROLL_REMINDER_VISIBLE_SLOT_COUNT = 1.25d;
    public static final int SCROLL_REMINDER_PEAKIN_CROSS_EXTRA_WIDTH_DP = 24;
    public static final WidgetUtil INSTANCE = new WidgetUtil();
    private static final String TAG = "WidgetUtil";
    private static final int defaultBGColor = R.color.sf_default_border_bg;
    private static final int defaultBorderColor = R.color.sf_transparent;

    /* JADX INFO: renamed from: resources$delegate, reason: from kotlin metadata */
    private static final Lazy resources = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.GJpNs6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetUtil.resources_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: widgetVerticalMargin$delegate, reason: from kotlin metadata */
    private static final Lazy widgetVerticalMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.FOuNY
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.widgetVerticalMargin_delegate$lambda$1());
        }
    });

    /* JADX INFO: renamed from: widgetLeftMargin$delegate, reason: from kotlin metadata */
    private static final Lazy widgetLeftMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.C7hy1o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.widgetLeftMargin_delegate$lambda$2());
        }
    });

    /* JADX INFO: renamed from: widgetRightMargin$delegate, reason: from kotlin metadata */
    private static final Lazy widgetRightMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.MNBnd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.widgetRightMargin_delegate$lambda$3());
        }
    });

    /* JADX INFO: renamed from: titleSubtitleGap$delegate, reason: from kotlin metadata */
    private static final Lazy titleSubtitleGap = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.XaeRKn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.titleSubtitleGap_delegate$lambda$4());
        }
    });

    /* JADX INFO: renamed from: itemLeftMargin$delegate, reason: from kotlin metadata */
    private static final Lazy itemLeftMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.F2eIDhA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.itemLeftMargin_delegate$lambda$5());
        }
    });

    /* JADX INFO: renamed from: itemRightMargin$delegate, reason: from kotlin metadata */
    private static final Lazy itemRightMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.CadWAic
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.itemRightMargin_delegate$lambda$6());
        }
    });

    /* JADX INFO: renamed from: wTopBottomMarginV2$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomMarginV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.MkXy0K3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomMarginV2_delegate$lambda$7());
        }
    });

    /* JADX INFO: renamed from: wTopBottomNonBorderedNonBannerMarginV2$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomNonBorderedNonBannerMarginV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.B7jyquGm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomNonBorderedNonBannerMarginV2_delegate$lambda$8());
        }
    });

    /* JADX INFO: renamed from: wLeftRightMarginV2$delegate, reason: from kotlin metadata */
    private static final Lazy wLeftRightMarginV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.IGWlX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wLeftRightMarginV2_delegate$lambda$9());
        }
    });

    /* JADX INFO: renamed from: wLeftRightPaddingV2$delegate, reason: from kotlin metadata */
    private static final Lazy wLeftRightPaddingV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.Wl27nX2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wLeftRightPaddingV2_delegate$lambda$10());
        }
    });

    /* JADX INFO: renamed from: wTopBottomPaddingV2$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomPaddingV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.Sk4GIh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomPaddingV2_delegate$lambda$11());
        }
    });

    /* JADX INFO: renamed from: wTopBottomItemSpacingV2$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomItemSpacingV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.UhFXwfhx
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomItemSpacingV2_delegate$lambda$12());
        }
    });

    /* JADX INFO: renamed from: cardCarouselMinHeight$delegate, reason: from kotlin metadata */
    private static final Lazy cardCarouselMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.OTtpwH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetUtil.cardCarouselMinHeight_delegate$lambda$13();
        }
    });

    /* JADX INFO: renamed from: cardCarouselMaxHeight$delegate, reason: from kotlin metadata */
    private static final Lazy cardCarouselMaxHeight = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.QeEV5ji
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetUtil.cardCarouselMaxHeight_delegate$lambda$14();
        }
    });

    /* JADX INFO: renamed from: wLeftRightItemSpacingV2$delegate, reason: from kotlin metadata */
    private static final Lazy wLeftRightItemSpacingV2 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.S104V
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wLeftRightItemSpacingV2_delegate$lambda$15());
        }
    });

    /* JADX INFO: renamed from: wLeftRightMargin$delegate, reason: from kotlin metadata */
    private static final Lazy wLeftRightMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.Xad7syi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wLeftRightMargin_delegate$lambda$16());
        }
    });

    /* JADX INFO: renamed from: wTopBottomMargin$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.MHwrO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomMargin_delegate$lambda$17());
        }
    });

    /* JADX INFO: renamed from: wTopBottomNonBorderedNonBannerMargin$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomNonBorderedNonBannerMargin = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.DuA2vx
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomNonBorderedNonBannerMargin_delegate$lambda$18());
        }
    });

    /* JADX INFO: renamed from: wTopBottomPadding$delegate, reason: from kotlin metadata */
    private static final Lazy wTopBottomPadding = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.EfnyevO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(WidgetUtil.wTopBottomPadding_delegate$lambda$19());
        }
    });
    private static final float titleSizeV2 = 12.0f;
    private static final float itemTitleSizeV2 = 14.0f;
    public static final int $stable = 8;

    private WidgetUtil() {
    }

    public static /* synthetic */ int calculateItemWidth$default(WidgetUtil widgetUtil, ViewGroup viewGroup, ViewGroup viewGroup2, int i10, String str, int i11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            i11 = 2;
        }
        return widgetUtil.calculateItemWidth(viewGroup, viewGroup2, i10, str, i11);
    }

    @JvmStatic
    public static final int calculateItemWidthForReco(ViewGroup parentRV, ViewGroup parent) {
        int measuredWidth;
        Intrinsics.checkNotNullParameter(parentRV, "parentRV");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parentRV.getMeasuredWidth() != 0) {
            measuredWidth = parentRV.getMeasuredWidth();
        } else if (parentRV.getParent() instanceof ViewGroup) {
            ViewParent parent2 = parentRV.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            measuredWidth = ((ViewGroup) parent2).getMeasuredWidth();
        } else {
            measuredWidth = parent.getMeasuredWidth();
        }
        WidgetUtil widgetUtil = INSTANCE;
        return (int) ((((((double) measuredWidth) - ((double) widgetUtil.getWidgetLeftMargin())) - ((double) widgetUtil.getItemLeftMargin())) / ((double) 122)) * ((double) 100));
    }

    @JvmStatic
    public static final int calculateScrollReminderPeakinItemWidthPx(ViewGroup parentRV, ViewGroup recyclerView, int interItemSpacingPx, int crossExtraWidthPx) {
        int width;
        int measuredWidth;
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(parentRV, "parentRV");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (recyclerView.getMeasuredWidth() > 0) {
            width = recyclerView.getMeasuredWidth();
        } else {
            width = recyclerView.getWidth() > 0 ? recyclerView.getWidth() : 0;
        }
        int paddingLeft = recyclerView.getPaddingLeft() + recyclerView.getPaddingRight();
        if (width > 0) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(width - paddingLeft, 0);
        } else {
            if (parentRV.getMeasuredWidth() != 0) {
                measuredWidth = parentRV.getMeasuredWidth();
            } else if (parentRV.getParent() instanceof ViewGroup) {
                ViewParent parent = parentRV.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                measuredWidth = ((ViewGroup) parent).getMeasuredWidth();
            } else {
                measuredWidth = recyclerView.getMeasuredWidth();
            }
            WidgetUtil widgetUtil = INSTANCE;
            iCoerceAtLeast = RangesKt.coerceAtLeast((int) (((((double) measuredWidth) - ((double) widgetUtil.getWidgetLeftMargin())) - ((double) widgetUtil.getItemLeftMargin())) - ((double) paddingLeft)), 0);
        }
        return RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(MathKt.roundToInt(((double) RangesKt.coerceAtLeast(iCoerceAtLeast - interItemSpacingPx, 0)) / PEAKIN_SCROLL_REMINDER_VISIBLE_SLOT_COUNT), 0) + RangesKt.coerceAtLeast(crossExtraWidthPx, 0), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer cardCarouselMaxHeight_delegate$lambda$14() {
        return Integer.valueOf((int) INSTANCE.getResources().getDimension(R.dimen.dimen_100dp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer cardCarouselMinHeight_delegate$lambda$13() {
        return Integer.valueOf((int) INSTANCE.getResources().getDimension(R.dimen.dimen_80dp));
    }

    @JvmStatic
    public static final boolean checkHeaderAnimationTabVisibility(View view) {
        if (view == null || view.isCacheResponse() || view.getPropertiesMap() == null) {
            return false;
        }
        return (TextUtils.isEmpty(getTabVText(view, SFConstants.TAB_VTEXT1)) && TextUtils.isEmpty(getTabVText(view, SFConstants.TAB_VTEXT2))) ? false : true;
    }

    @JvmStatic
    public static final Drawable getFallbackDrawable(Context context, CustomAction mCustomAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.rv_divider);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E.setColorFilter(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.black, null, mCustomAction), false, 4, null), PorterDuff.Mode.SRC_IN);
        }
        return drawableOsx7Pl0E;
    }

    @JvmStatic
    public static final int[] getGradientColorArray(View view, Context context) {
        String[] bgGradint;
        Properties properties;
        MetaLayout metaLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        if (view == null || (metaLayout = view.getmMetaLayout()) == null || (bgGradint = metaLayout.getMBgGradient()) == null) {
            bgGradint = (view == null || (properties = view.getProperties()) == null) ? null : properties.getBgGradint();
            if (bgGradint == null) {
                return null;
            }
        }
        if (bgGradint.length == 0) {
            return null;
        }
        List mutableList = ArraysKt.toMutableList(bgGradint);
        if (mutableList.size() == 1) {
            mutableList.add(mutableList.get(0));
        }
        int size = mutableList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = SFSColorUtils.getParsedColor((String) mutableList.get(i10), context, R.color.sf_white);
        }
        return iArr;
    }

    @JvmStatic
    public static final GradientDrawable getItemBorderColor(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return getItemBorderColor$default(item, null, 2, null);
    }

    public static /* synthetic */ GradientDrawable getItemBorderColor$default(Item item, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = SFArtifact.getInstance().getContext();
        }
        return getItemBorderColor(item, context);
    }

    @JvmStatic
    private static final String getTabVText(View view, String key) {
        return (view == null || view.getPropertiesMap() == null || view.getPropertiesMap().getString(key) == null) ? "" : view.getPropertiesMap().getString(key);
    }

    @JvmStatic
    public static final String getTabVText1(View view) {
        return getTabVText(view, SFConstants.TAB_VTEXT1);
    }

    @JvmStatic
    public static final String getTabVText2(View view) {
        return getTabVText(view, SFConstants.TAB_VTEXT2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float itemLeftMargin_delegate$lambda$5() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightItemSpacing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float itemRightMargin_delegate$lambda$6() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightItemSpacing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Resources resources_delegate$lambda$0() {
        return SFArtifact.getInstance().getContext().getResources();
    }

    public static /* synthetic */ void setBgAndRadiusV2$default(WidgetUtil widgetUtil, View view, Context context, ViewGroup viewGroup, Float f10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f10 = null;
        }
        widgetUtil.setBgAndRadiusV2(view, context, viewGroup, f10);
    }

    public static /* synthetic */ void setBgColorV2$default(WidgetUtil widgetUtil, View view, Context context, ViewGroup viewGroup, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = R.color.transparent;
        }
        widgetUtil.setBgColorV2(view, context, viewGroup, i10);
    }

    public static /* synthetic */ void setBorderColor$default(WidgetUtil widgetUtil, View view, Context context, ViewGroup viewGroup, int i10, CustomAction customAction, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = R.color.sf_default_border_bg;
        }
        widgetUtil.setBorderColor(view, context, viewGroup, i10, customAction);
    }

    public static /* synthetic */ void setContainerBackground$default(WidgetUtil widgetUtil, View view, Context context, android.view.View view2, android.view.View view3, ViewGroup viewGroup, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            view2 = null;
        }
        if ((i10 & 8) != 0) {
            view3 = null;
        }
        widgetUtil.setContainerBackground(view, context, view2, view3, viewGroup);
    }

    public static /* synthetic */ void setItemBgAndRadiusV2$default(WidgetUtil widgetUtil, Item item, Context context, ViewGroup viewGroup, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = R.color.transparent;
        }
        widgetUtil.setItemBgAndRadiusV2(item, context, viewGroup, i10);
    }

    public static /* synthetic */ void setTopAndBottomRadius$default(WidgetUtil widgetUtil, View view, Context context, GradientDrawable gradientDrawable, Float f10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f10 = null;
        }
        widgetUtil.setTopAndBottomRadius(view, context, gradientDrawable, f10);
    }

    public static /* synthetic */ void setWidgetContainerMargin$default(WidgetUtil widgetUtil, ViewGroup viewGroup, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = -1.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = -1.0f;
        }
        if ((i10 & 8) != 0) {
            f12 = -1.0f;
        }
        if ((i10 & 16) != 0) {
            f13 = -1.0f;
        }
        widgetUtil.setWidgetContainerMargin(viewGroup, f10, f11, f12, f13);
    }

    public static /* synthetic */ void setWidgetContainerPadding$default(WidgetUtil widgetUtil, ViewGroup viewGroup, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = -1.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = -1.0f;
        }
        if ((i10 & 8) != 0) {
            f12 = -1.0f;
        }
        if ((i10 & 16) != 0) {
            f13 = -1.0f;
        }
        widgetUtil.setWidgetContainerPadding(viewGroup, f10, f11, f12, f13);
    }

    public static /* synthetic */ List shuffleList$default(WidgetUtil widgetUtil, List list, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return widgetUtil.shuffleList(list, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float titleSubtitleGap_delegate$lambda$4() {
        return INSTANCE.getResources().getDimension(R.dimen.dimen_3dp);
    }

    public static /* synthetic */ void updateContainerBackGround$default(WidgetUtil widgetUtil, View view, Context context, ViewGroup viewGroup, int i10, CustomAction customAction, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = R.color.sf_default_border_bg;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            customAction = null;
        }
        widgetUtil.updateContainerBackGround(view, context, viewGroup, i12, customAction);
    }

    public static /* synthetic */ void updateContainerBackground$default(WidgetUtil widgetUtil, android.view.View view, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 1;
        }
        widgetUtil.updateContainerBackground(view, str, str2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wLeftRightItemSpacingV2_delegate$lambda$15() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightItemSpacingV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wLeftRightMarginV2_delegate$lambda$9() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightMarginV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wLeftRightMargin_delegate$lambda$16() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wLeftRightPaddingV2_delegate$lambda$10() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightPaddingV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomItemSpacingV2_delegate$lambda$12() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomItemSpacingV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomMarginV2_delegate$lambda$7() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomMarginV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomMargin_delegate$lambda$17() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomNonBorderedNonBannerMarginV2_delegate$lambda$8() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomNonBorderedNonBannerMarginV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomNonBorderedNonBannerMargin_delegate$lambda$18() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomNonBorderedNonBannerMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomPaddingV2_delegate$lambda$11() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomPaddingV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float wTopBottomPadding_delegate$lambda$19() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomPadding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float widgetLeftMargin_delegate$lambda$2() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightPadding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float widgetRightMargin_delegate$lambda$3() {
        return INSTANCE.getResources().getDimension(R.dimen.wLeftRightPadding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float widgetVerticalMargin_delegate$lambda$1() {
        return INSTANCE.getResources().getDimension(R.dimen.wTopBottomPadding);
    }

    public final void adjustGuideLinesForBorder(boolean isBorderPresent, boolean isVHBorderApplied, Guideline glTop, Guideline glBottom, Guideline glStart, Guideline glEnd) {
        int widgetVerticalMargin2;
        int widgetLeftMargin2;
        int widgetRightMargin2;
        if (isBorderPresent) {
            widgetVerticalMargin2 = (int) getWidgetVerticalMargin();
            widgetLeftMargin2 = (int) getWidgetLeftMargin();
            widgetRightMargin2 = (int) getWidgetRightMargin();
        } else {
            widgetVerticalMargin2 = 0;
            widgetLeftMargin2 = 0;
            widgetRightMargin2 = 0;
        }
        if (isBorderPresent != isVHBorderApplied) {
            if (glTop != null) {
                glTop.setGuidelineBegin(widgetVerticalMargin2);
            }
            if (glBottom != null) {
                glBottom.setGuidelineEnd(widgetVerticalMargin2);
            }
            if (glStart != null) {
                glStart.setGuidelineBegin(widgetLeftMargin2);
            }
            if (glEnd != null) {
                glEnd.setGuidelineEnd(widgetRightMargin2);
            }
        }
    }

    public final void applyViewTabBigImageDimensions(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = p497q7.LNd998w.osx7Pl0E(69);
        layoutParams.height = p497q7.LNd998w.osx7Pl0E(28);
        imageView.setLayoutParams(layoutParams);
    }

    public final void applyViewTabIconMarginEnd(ImageView imageView, String viewTabType, int bigImageMarginEndDp, int defaultMarginEndDp) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (!StringsKt.equals(SFConstants.TYPE_BIG_IMAGE, viewTabType, true)) {
            bigImageMarginEndDp = defaultMarginEndDp;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(p497q7.LNd998w.osx7Pl0E(bigImageMarginEndDp));
        }
        if (marginLayoutParams != null) {
            imageView.setLayoutParams(marginLayoutParams);
        }
    }

    public final void applyViewTabIconSize(ImageView imageView, String viewTabType, int defaultSizeDp) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (StringsKt.equals(SFConstants.TYPE_BIG_IMAGE, viewTabType, true)) {
            applyViewTabBigImageDimensions(imageView);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = p497q7.LNd998w.osx7Pl0E(defaultSizeDp);
        layoutParams.height = p497q7.LNd998w.osx7Pl0E(defaultSizeDp);
        imageView.setLayoutParams(layoutParams);
    }

    public final int calculateItemWidth(ViewGroup parentRV, ViewGroup parent, int percentageWidth, String storefrontUIType, int noOfSubViews) {
        int measuredWidth;
        double widgetLeftMargin2;
        float f10;
        float itemRightMargin2;
        Intrinsics.checkNotNullParameter(parentRV, "parentRV");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
        if (parentRV.getMeasuredWidth() != 0) {
            measuredWidth = parentRV.getMeasuredWidth();
        } else if (parentRV.getParent() instanceof ViewGroup) {
            ViewParent parent2 = parentRV.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            measuredWidth = ((ViewGroup) parent2).getMeasuredWidth();
        } else {
            measuredWidth = parent.getMeasuredWidth();
        }
        if ("v2".equals(storefrontUIType)) {
            widgetLeftMargin2 = ((double) measuredWidth) - (((double) getWLeftRightMarginV2()) * ((double) 2));
            f10 = noOfSubViews - 1;
            itemRightMargin2 = getWLeftRightMarginV2();
        } else {
            widgetLeftMargin2 = ((double) measuredWidth) - (((double) getWidgetLeftMargin()) * ((double) 2));
            f10 = noOfSubViews - 1;
            itemRightMargin2 = getItemRightMargin();
        }
        return MathKt.roundToInt(((widgetLeftMargin2 - ((double) (f10 * itemRightMargin2))) / ((double) 100)) * ((double) percentageWidth));
    }

    public final Integer getCardCarouselMaxHeight() {
        return (Integer) cardCarouselMaxHeight.getValue();
    }

    public final Integer getCardCarouselMinHeight() {
        return (Integer) cardCarouselMinHeight.getValue();
    }

    public final GradientDrawable getCustomBackground(Context context, int bgColor, int cornerRadius, int strokeColor, int strokeWidth, int[] gradientColorArr, GradientDrawable.Orientation gradientOrientation) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (gradientColorArr != null) {
            gradientDrawable.setColors(gradientColorArr);
            gradientDrawable.setOrientation(gradientOrientation);
        } else {
            gradientDrawable.setColor(bgColor);
            gradientDrawable.setStroke(strokeWidth, strokeColor);
        }
        gradientDrawable.setCornerRadius(cornerRadius);
        return gradientDrawable;
    }

    public final int getDefColor(String storefrontUIType) {
        Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
        return Intrinsics.areEqual(storefrontUIType, "v1") ? R.color.color_000000 : R.color.color_ffffff;
    }

    public final int getDefaultBGColor() {
        return defaultBGColor;
    }

    public final int getDefaultBorderColor() {
        return defaultBorderColor;
    }

    public final GradientDrawable.Orientation getGradientOrientation(MetaLayout layout) {
        return getGradientOrientationAlignment(layout != null ? layout.getGradientAlignment() : null);
    }

    public final GradientDrawable.Orientation getGradientOrientationAlignment(String alignment) {
        if (StringsKt.equals(alignment, SFConstants.DIAGONAL_TOP_LEFT, true)) {
            return GradientDrawable.Orientation.TL_BR;
        }
        if (StringsKt.equals(alignment, SFConstants.DIAGONAL_TOP_RIGHT, true)) {
            return GradientDrawable.Orientation.TR_BL;
        }
        if (StringsKt.equals(alignment, SFConstants.VERTICAL_TOP, true)) {
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return StringsKt.equals(alignment, SFConstants.HORIZONTAL_LEFT, true) ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TOP_BOTTOM;
    }

    public final int[] getIntGradientColorArray(String[] hexArray, String defHex, Context context) {
        Intrinsics.checkNotNullParameter(defHex, "defHex");
        Intrinsics.checkNotNullParameter(context, "context");
        if (hexArray == null) {
            hexArray = new String[0];
        }
        if (hexArray.length == 0) {
            hexArray = new String[]{defHex};
        }
        if (hexArray.length == 0) {
            return null;
        }
        List mutableList = ArraysKt.toMutableList(hexArray);
        if (mutableList.size() == 1) {
            mutableList.add(mutableList.get(0));
        }
        int size = mutableList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = SFSColorUtils.getParsedColor((String) mutableList.get(i10), context, R.color.sf_white);
        }
        return iArr;
    }

    public final int[] getItemGradientColorArray(Item item, Context context) {
        String[] mBgGradient;
        Item.LayoutData layout;
        Intrinsics.checkNotNullParameter(context, "context");
        if (item == null || (layout = item.getLayout()) == null || (mBgGradient = layout.getMBgGradient()) == null) {
            mBgGradient = new String[0];
        }
        if (mBgGradient.length == 0) {
            return null;
        }
        List mutableList = ArraysKt.toMutableList(mBgGradient);
        if (mutableList.size() == 1) {
            mutableList.add(mutableList.get(0));
        }
        int size = mutableList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = SFSColorUtils.getParsedColor((String) mutableList.get(i10), context, R.color.sf_white);
        }
        return iArr;
    }

    public final float getItemLeftMargin() {
        return ((Number) itemLeftMargin.getValue()).floatValue();
    }

    public final float getItemRightMargin() {
        return ((Number) itemRightMargin.getValue()).floatValue();
    }

    public final float getItemTitleSizeV2() {
        return itemTitleSizeV2;
    }

    public final double getRatioForComboStatic(int percentage) {
        if (percentage == 26) {
            return 2.1818181818181817d;
        }
        if (percentage == 40) {
            return 1.411764705882353d;
        }
        if (percentage == 48) {
            return 1.177914110429448d;
        }
        if (percentage != 52) {
            return percentage != 60 ? 1.411764705882353d : 0.9411764705882353d;
        }
        return 1.0909090909090908d;
    }

    public final Resources getResources() {
        return (Resources) resources.getValue();
    }

    public final String getTAG() {
        return TAG;
    }

    public final void getTitleLayoutParam(float leftmargin, float topmargin, Context context, ViewGroup viewGroup, android.view.View title) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (viewGroup instanceof ConstraintLayout) {
            layoutParams = title != null ? title.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = (int) topmargin;
            ViewGroup.LayoutParams layoutParams2 = title.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).leftMargin = (int) leftmargin;
            return;
        }
        if (viewGroup instanceof RelativeLayout) {
            layoutParams = title != null ? title.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) topmargin;
            ViewGroup.LayoutParams layoutParams3 = title.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams3).leftMargin = (int) leftmargin;
            return;
        }
        layoutParams = title != null ? title.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) topmargin;
        ViewGroup.LayoutParams layoutParams4 = title.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).leftMargin = (int) leftmargin;
    }

    public final float getTitleSizeV2() {
        return titleSizeV2;
    }

    public final float getTitleSubtitleGap() {
        return ((Number) titleSubtitleGap.getValue()).floatValue();
    }

    public final double getVisibleHeightPercentage(android.view.View view) {
        if (view != null) {
            Rect rect = new Rect();
            boolean localVisibleRect = view.getLocalVisibleRect(rect);
            double dHeight = (((double) rect.height()) / ((double) view.getMeasuredHeight())) * ((double) 100);
            if (localVisibleRect) {
                return dHeight;
            }
        }
        return 0.0d;
    }

    public final float getWLeftRightItemSpacingV2() {
        return ((Number) wLeftRightItemSpacingV2.getValue()).floatValue();
    }

    public final float getWLeftRightMargin() {
        return ((Number) wLeftRightMargin.getValue()).floatValue();
    }

    public final float getWLeftRightMarginV2() {
        return ((Number) wLeftRightMarginV2.getValue()).floatValue();
    }

    public final float getWLeftRightPaddingV2() {
        return ((Number) wLeftRightPaddingV2.getValue()).floatValue();
    }

    public final float getWTopBottomItemSpacingV2() {
        return ((Number) wTopBottomItemSpacingV2.getValue()).floatValue();
    }

    public final float getWTopBottomMargin() {
        return ((Number) wTopBottomMargin.getValue()).floatValue();
    }

    public final float getWTopBottomMarginV2() {
        return ((Number) wTopBottomMarginV2.getValue()).floatValue();
    }

    public final float getWTopBottomNonBorderedNonBannerMargin() {
        return ((Number) wTopBottomNonBorderedNonBannerMargin.getValue()).floatValue();
    }

    public final float getWTopBottomNonBorderedNonBannerMarginV2() {
        return ((Number) wTopBottomNonBorderedNonBannerMarginV2.getValue()).floatValue();
    }

    public final float getWTopBottomPadding() {
        return ((Number) wTopBottomPadding.getValue()).floatValue();
    }

    public final float getWTopBottomPaddingV2() {
        return ((Number) wTopBottomPaddingV2.getValue()).floatValue();
    }

    public final GradientDrawable getWidgetBackground(Context context, int strokecolor, int bgcolor, int strokeWidth) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.widget_border);
        GradientDrawable gradientDrawable = drawableOsx7Pl0E instanceof GradientDrawable ? (GradientDrawable) drawableOsx7Pl0E : null;
        if (gradientDrawable != null) {
            gradientDrawable.clearColorFilter();
            try {
                gradientDrawable.setColor(bgcolor);
                gradientDrawable.setStroke(strokeWidth, strokecolor);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return gradientDrawable;
    }

    public final float getWidgetLeftMargin() {
        return ((Number) widgetLeftMargin.getValue()).floatValue();
    }

    public final float getWidgetRightMargin() {
        return ((Number) widgetRightMargin.getValue()).floatValue();
    }

    public final float getWidgetVerticalMargin() {
        return ((Number) widgetVerticalMargin.getValue()).floatValue();
    }

    public final boolean isBgGradientPresent(View view) {
        Properties properties;
        MetaLayout metaLayout;
        String[] bgGradint = null;
        String[] mBgGradient = (view == null || (metaLayout = view.getmMetaLayout()) == null) ? null : metaLayout.getMBgGradient();
        if (mBgGradient != null && mBgGradient.length != 0) {
            return true;
        }
        if (view != null && (properties = view.getProperties()) != null) {
            bgGradint = properties.getBgGradint();
        }
        return (bgGradint == null || bgGradint.length == 0) ? false : true;
    }

    public final void resetViewTabCtaImageLayout(ImageView imageView, int defaultHeightDp) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = p497q7.LNd998w.osx7Pl0E(defaultHeightDp);
        imageView.setLayoutParams(layoutParams);
    }

    public final void setBgAndRadiusV2(View view, Context context, ViewGroup viewGroup, Float radius) {
        MetaLayout metaLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (view != null && (metaLayout = view.getmMetaLayout()) != null) {
            int[] gradientColorArray = getGradientColorArray(view, context);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            String gradientAlignment = metaLayout.getGradientAlignment();
            if (gradientAlignment != null) {
                if (StringsKt.equals(gradientAlignment, SFConstants.DIAGONAL_TOP_LEFT, true)) {
                    orientation = GradientDrawable.Orientation.TL_BR;
                } else if (StringsKt.equals(gradientAlignment, SFConstants.DIAGONAL_TOP_RIGHT, true)) {
                    orientation = GradientDrawable.Orientation.TR_BL;
                } else if (!StringsKt.equals(gradientAlignment, SFConstants.VERTICAL_TOP, true) && StringsKt.equals(gradientAlignment, SFConstants.HORIZONTAL_LEFT, true)) {
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                }
            }
            if (gradientColorArray != null) {
                gradientDrawable = new GradientDrawable(orientation, gradientColorArray);
            } else {
                gradientDrawable.setColor(ColorStateList.valueOf(SFSColorUtils.getParsedColor(metaLayout.getBgColor(), context, R.color.transparent)));
            }
        }
        setTopAndBottomRadius(view, context, gradientDrawable, radius);
        viewGroup.setBackground(gradientDrawable);
    }

    public final void setBgColorV2(View view, Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        setBgColorV2$default(this, view, context, viewGroup, 0, 8, null);
    }

    public final void setBorderColor(View view, Context context, ViewGroup viewGroup, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        setBorderColor$default(this, view, context, viewGroup, 0, customAction, 8, null);
    }

    public final void setContainerBackground(View view, Context context, android.view.View view2, ViewGroup parentLayout) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        setContainerBackground$default(this, view, context, view2, null, parentLayout, 8, null);
    }

    public final void setCornerRadiusInView(android.view.View view, int cornerRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(cornerRadius);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E});
        gradientDrawable.setColor(color);
        view.setBackground(gradientDrawable);
    }

    public final RippleDrawable setCustomForegroundCornerRadiiPx(Context context, float[] cornerRadiusPx, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cornerRadiusPx, "cornerRadiusPx");
        if (cornerRadiusPx.length != 8) {
            return setCustomForeground(context, Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.card_2xn_corner_outer)), customAction);
        }
        try {
            SFPalette.BG bg2 = SFPalette.BG.ITEM_RIPPLE_COLOR;
            int i10 = R.color.gray_background_color;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, customAction), false, 4, null));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, customAction), false, 4, null));
            gradientDrawable.setCornerRadii(cornerRadiusPx);
            return new RippleDrawable(colorStateListValueOf, null, gradientDrawable);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public final GradientDrawable setFooterBackground(Context context, int bgcolor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.sf_footer_round);
        Intrinsics.checkNotNull(drawableOsx7Pl0E, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableOsx7Pl0E;
        gradientDrawable.clearColorFilter();
        try {
            gradientDrawable.setColor(bgcolor);
            return gradientDrawable;
        } catch (Exception e10) {
            e10.getMessage();
            return gradientDrawable;
        }
    }

    public final void setItemBgAndRadiusV2(Item item, Context context, ViewGroup viewGroup, int itemBGColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        setItemBgAndRadiusV2$default(this, item, context, viewGroup, null, null, null, null, null, null, itemBGColor, 384, null);
    }

    public final void setTopAndBottomRadius(View view, Context context, GradientDrawable gradientDrawable, Float radius) {
        SFJsonObject propertiesMap;
        SFJsonObject propertiesMap2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gradientDrawable, "gradientDrawable");
        if ((view != null ? view.getPropertiesMap() : null) == null || (propertiesMap = view.getPropertiesMap()) == null || !propertiesMap.containsKey("top_radius") || (propertiesMap2 = view.getPropertiesMap()) == null || !propertiesMap2.containsKey("bottom_radius")) {
            if (radius != null) {
                gradientDrawable.setCornerRadius(ViewUtils.convertDpToPixel(radius.floatValue(), context));
                return;
            }
            return;
        }
        SFJsonObject propertiesMap3 = view.getPropertiesMap();
        float f10 = 0.0f;
        float fConvertDpToPixel = ViewUtils.convertDpToPixel(Math.abs((propertiesMap3 == null || (string2 = propertiesMap3.getString("top_radius")) == null) ? 0.0f : Float.parseFloat(string2)), context);
        SFJsonObject propertiesMap4 = view.getPropertiesMap();
        if (propertiesMap4 != null && (string = propertiesMap4.getString("bottom_radius")) != null) {
            f10 = Float.parseFloat(string);
        }
        float fConvertDpToPixel2 = ViewUtils.convertDpToPixel(Math.abs(f10), context);
        gradientDrawable.setCornerRadii(new float[]{fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel2, fConvertDpToPixel2, fConvertDpToPixel2, fConvertDpToPixel2});
    }

    public final void setUPIWidgetBackground(View view, Context context, LinearLayout upiview, Drawable widgetBg) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiview, "upiview");
        Intrinsics.checkNotNullParameter(widgetBg, "widgetBg");
        upiview.setBackground(setWidgetBackground(context, SFSColorUtils.getParsedColor(view.getProperties().getTabBgColor(), context, R.color.sf_new_white), widgetBg));
    }

    public final GradientDrawable setWidgetBackground(Context context, int bgcolor, Drawable widgetBg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetBg, "widgetBg");
        GradientDrawable gradientDrawable = (GradientDrawable) widgetBg;
        gradientDrawable.clearColorFilter();
        try {
            gradientDrawable.setColor(bgcolor);
            return gradientDrawable;
        } catch (Exception e10) {
            e10.getMessage();
            return gradientDrawable;
        }
    }

    public final void setWidgetContainerMargin(ViewGroup layout, float left, float top, float right, float bottom) {
        ViewGroup.MarginLayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (layout instanceof LinearLayout) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        } else if (layout instanceof ConstraintLayout) {
            layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        } else {
            ViewGroup.LayoutParams layoutParams2 = layout.getLayoutParams();
            layoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        }
        if (layoutParams != null) {
            layoutParams.setMargins(left == -1.0f ? layoutParams.leftMargin : (int) left, top == -1.0f ? layoutParams.topMargin : (int) top, right == -1.0f ? layoutParams.rightMargin : (int) right, bottom == -1.0f ? layoutParams.bottomMargin : (int) bottom);
            layout.setLayoutParams(layoutParams);
        }
    }

    public final void setWidgetContainerPadding(ViewGroup layout, float left, float top, float right, float bottom) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setPadding(left == -1.0f ? layout.getPaddingLeft() : (int) left, top == -1.0f ? layout.getPaddingTop() : (int) top, right == -1.0f ? layout.getPaddingRight() : (int) right, bottom == -1.0f ? layout.getPaddingBottom() : (int) bottom);
    }

    public final List<Object> shuffleList(List<? extends Object> list, int initialIndex, int endIndex) {
        Intrinsics.checkNotNullParameter(list, "list");
        return CollectionsKt.shuffled(list).subList(initialIndex, endIndex);
    }

    public final void updateContainerBackGround(View view, Context context, ViewGroup parentLayout, int defaultWidgetBg, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        setBorderColor(view, context, parentLayout, defaultWidgetBg, customAction);
    }

    public final void updateContainerBackground(android.view.View viewGroup, String borderColor, String backgroundColor, int strokeWidth) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (StringUtils.isEmpty(borderColor) && StringUtils.isEmpty(backgroundColor)) {
            return;
        }
        Context context = viewGroup.getContext();
        updateContainerBackground(viewGroup, SFSColorUtils.getParsedColor(borderColor, context, R.color.input_stroke_color), SFSColorUtils.getParsedColor(backgroundColor, context, R.color.sf_transparent), strokeWidth);
    }

    public final void updateViewGroupTopBottomMargin(MetaLayout metaLayout, ViewGroup viewGroup, Context context, int defaultTopBottomMargin) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(context, "context");
        if (metaLayout == null || !(viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = metaLayout.getTopMargin() == -1.0f ? defaultTopBottomMargin : ViewUtils.convertDpToPixel(metaLayout.getTopMargin(), context);
        if (metaLayout.getBottomMargin() != -1.0f) {
            defaultTopBottomMargin = ViewUtils.convertDpToPixel(metaLayout.getBottomMargin(), context);
        }
        marginLayoutParams.bottomMargin = defaultTopBottomMargin;
    }

    public final void updateWidgetTitleAsV2(TextView textview, boolean widgetHasStartPadding) {
        Intrinsics.checkNotNullParameter(textview, "textview");
        textview.setTextSize(1, titleSizeV2);
        textview.setAllCaps(true);
        ExtensionUtils.INSTANCE.setCustomFont(textview, textview.getContext(), SFConstants.INTER_SEMIBOLD);
        if (textview.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = textview.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(widgetHasStartPadding ? (int) INSTANCE.getWLeftRightMarginV2() : ((int) INSTANCE.getWLeftRightMarginV2()) * 2);
            marginLayoutParams.setMarginEnd((int) INSTANCE.getWLeftRightMarginV2());
        }
    }

    @JvmStatic
    public static final GradientDrawable getItemBorderColor(Item item, Context context) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = R.color.sf_white;
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, i10);
        int i11 = R.color.color_21101010;
        int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, i11);
        Item.LayoutData layout = item.getLayout();
        if (layout != null) {
            String bgColor = layout.getBgColor();
            if (bgColor != null) {
                iELbhX59K = SFSColorUtils.getParsedColor(bgColor, context, i10);
            }
            String borderColor = layout.getBorderColor();
            if (borderColor != null) {
                iELbhX59K2 = SFSColorUtils.getParsedColor(borderColor, context, i11);
            }
        }
        return INSTANCE.getWidgetBackground(context, iELbhX59K2, iELbhX59K, 2);
    }

    public static /* synthetic */ void updateContainerBackground$default(WidgetUtil widgetUtil, android.view.View view, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            i12 = 1;
        }
        widgetUtil.updateContainerBackground(view, i10, i11, i12);
    }

    public final void setBgColorV2(View view, Context context, ViewGroup parentLayout, int defaultWidgetBg) {
        Intrinsics.checkNotNullParameter(context, "context");
        MetaLayout metaLayout = view != null ? view.getmMetaLayout() : null;
        int parsedColor = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, context, defaultWidgetBg);
        if (parentLayout != null) {
            parentLayout.setBackgroundColor(parsedColor);
        }
    }

    public final void setBorderColor(View view, Context context, ViewGroup parentLayout, int defaultWidgetBg, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        MetaLayout metaLayout = view != null ? view.getmMetaLayout() : null;
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, defaultWidgetBg, metaLayout != null ? metaLayout.getBgColor() : null, customAction), false, 4, null);
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_BORDER, defaultBorderColor, metaLayout != null ? metaLayout.getmBoundaryColor() : null, customAction), false, 4, null);
        if (parentLayout != null) {
            parentLayout.setBackground(getWidgetBackground(context, iResolveColor$default2, iResolveColor$default, 1));
        }
    }

    public final void setContainerBackground(View view, Context context, ViewGroup parentLayout) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        setContainerBackground$default(this, view, context, null, null, parentLayout, 12, null);
    }

    public final RippleDrawable setCustomForeground(Context context, Integer radius, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, lLImZ.OPbNB);
        try {
            SFPalette.BG bg2 = SFPalette.BG.ITEM_RIPPLE_COLOR;
            int i10 = R.color.gray_background_color;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, customAction), false, 4, null));
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, null, customAction), false, 4, null));
            if (radius != null) {
                gradientDrawable.setCornerRadius(radius.intValue());
            }
            return new RippleDrawable(colorStateListValueOf, null, gradientDrawable);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public final void setItemBgAndRadiusV2(Item item, Context context, ViewGroup viewGroup, Float radius, int itemBGColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        setItemBgAndRadiusV2$default(this, item, context, viewGroup, radius, radius, radius, radius, null, null, itemBGColor, 384, null);
    }

    public final boolean updateContainerBackGround(View view, Context context, Group parentLayout, Guideline glTop, Guideline glBottom, Guideline glStart, Guideline glEnd, int widgetItemVerticalMargin, boolean isVHBorderApplied) {
        int widgetVerticalMargin2;
        int widgetLeftMargin2;
        int widgetRightMargin2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        Intrinsics.checkNotNullParameter(glTop, "glTop");
        Intrinsics.checkNotNullParameter(glBottom, "glBottom");
        Intrinsics.checkNotNullParameter(glStart, "glStart");
        Intrinsics.checkNotNullParameter(glEnd, "glEnd");
        MetaLayout metaLayout = view != null ? view.getmMetaLayout() : null;
        boolean zIsEmpty = TextUtils.isEmpty(metaLayout != null ? metaLayout.getmBoundaryColor() : null);
        boolean z10 = !zIsEmpty;
        int parsedColor = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, context, defaultBGColor);
        int parsedColor2 = SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getmBoundaryColor() : null, context, defaultBorderColor);
        if (zIsEmpty) {
            widgetVerticalMargin2 = 0;
            widgetLeftMargin2 = 0;
            widgetRightMargin2 = 0;
        } else {
            widgetVerticalMargin2 = (int) getWidgetVerticalMargin();
            widgetLeftMargin2 = (int) getWidgetLeftMargin();
            widgetRightMargin2 = (int) getWidgetRightMargin();
        }
        if (z10 != isVHBorderApplied) {
            glTop.setGuidelineBegin(widgetVerticalMargin2);
            glBottom.setGuidelineEnd(widgetVerticalMargin2);
            glStart.setGuidelineBegin(widgetLeftMargin2);
            glEnd.setGuidelineEnd(widgetRightMargin2);
        }
        Drawable background = parentLayout.getBackground();
        if (background instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.clearColorFilter();
            try {
                gradientDrawable.setColor(parsedColor);
                gradientDrawable.setStroke(1, parsedColor2);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return z10;
    }

    public static /* synthetic */ void setItemBgAndRadiusV2$default(WidgetUtil widgetUtil, Item item, Context context, ViewGroup viewGroup, Float f10, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            f10 = null;
        }
        Float f11 = f10;
        if ((i11 & 16) != 0) {
            i10 = R.color.transparent;
        }
        widgetUtil.setItemBgAndRadiusV2(item, context, viewGroup, f11, i10);
    }

    public static /* synthetic */ void updateContainerBackground$default(WidgetUtil widgetUtil, android.view.View view, SFBgColor sFBgColor, SFBorderColor sFBorderColor, Integer num, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            num = null;
        }
        widgetUtil.updateContainerBackground(view, sFBgColor, sFBorderColor, num);
    }

    public final void setContainerBackground(View view, Context context, android.view.View title, android.view.View subtitle, ViewGroup parentLayout) {
        String bgColor;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        if (view.getmMetaLayout() != null && !TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            bgColor = view.getmMetaLayout().getBgColor();
        } else {
            bgColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
        }
        if (view.getmMetaLayout() != null && !TextUtils.isEmpty(view.getmMetaLayout().getmBoundaryColor())) {
            str = view.getmMetaLayout().getmBoundaryColor();
        } else {
            str = SFConstants.SF_TRANSPARENT_COLOR_CONSTANT;
        }
        int parsedColor = SFSColorUtils.getParsedColor(bgColor, context);
        int parsedColor2 = SFSColorUtils.getParsedColor(str, context);
        if (view.getmMetaLayout() != null && !TextUtils.isEmpty(view.getmMetaLayout().getmBoundaryColor())) {
            getTitleLayoutParam(getWidgetLeftMargin(), getWidgetVerticalMargin(), context, parentLayout, title);
            if (subtitle != null) {
                getTitleLayoutParam(getWidgetLeftMargin(), getTitleSubtitleGap(), context, parentLayout, subtitle);
            }
        } else {
            getTitleLayoutParam(0.0f, getWidgetVerticalMargin(), context, parentLayout, title);
            if (subtitle != null) {
                getTitleLayoutParam(0.0f, getTitleSubtitleGap(), context, parentLayout, subtitle);
            }
        }
        parentLayout.setBackground(getWidgetBackground(context, parsedColor2, parsedColor, 1));
    }

    public final void setItemBgAndRadiusV2(Item item, Context context, ViewGroup viewGroup, Float topRadius, Float bottomRadius, int itemBGColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        setItemBgAndRadiusV2$default(this, item, context, viewGroup, topRadius, topRadius, bottomRadius, bottomRadius, null, null, itemBGColor, 384, null);
    }

    public final void setItemBgAndRadiusV2(Item item, Context context, ViewGroup viewGroup, Float topLeftRadius, Float topRightRadius, Float bottomRightRadius, Float bottomLeftRadius, Integer strokeWidth, Integer strokeColor, int itemBGColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (item != null) {
            if (item.getLayout() == null) {
                item.setLayout(new Item.LayoutData());
            }
            Item.LayoutData layout = item.getLayout();
            if (layout != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                WidgetUtil widgetUtil = INSTANCE;
                GradientDrawable.Orientation gradientOrientationAlignment = widgetUtil.getGradientOrientationAlignment(layout.getGradientAlignment());
                int[] itemGradientColorArray = widgetUtil.getItemGradientColorArray(item, context);
                if (itemGradientColorArray != null) {
                    gradientDrawable = new GradientDrawable(gradientOrientationAlignment, itemGradientColorArray);
                } else {
                    gradientDrawable.setColor(ColorStateList.valueOf(SFSColorUtils.getParsedColor(layout.getBgColor(), context, itemBGColor)));
                }
                gradientDrawable.setCornerRadii(new float[]{ViewUtils.convertDpToPixel(topLeftRadius != null ? topLeftRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(topLeftRadius != null ? topLeftRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(topRightRadius != null ? topRightRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(topRightRadius != null ? topRightRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(bottomRightRadius != null ? bottomRightRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(bottomRightRadius != null ? bottomRightRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(bottomLeftRadius != null ? bottomLeftRadius.floatValue() : 0.0f, context), ViewUtils.convertDpToPixel(bottomLeftRadius != null ? bottomLeftRadius.floatValue() : 0.0f, context)});
                if (strokeWidth != null && strokeColor != null) {
                    gradientDrawable.clearColorFilter();
                    try {
                        gradientDrawable.setStroke(strokeWidth.intValue(), strokeColor.intValue());
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                viewGroup.setBackground(gradientDrawable);
            }
        }
    }

    public static /* synthetic */ void setItemBgAndRadiusV2$default(WidgetUtil widgetUtil, Item item, Context context, ViewGroup viewGroup, Float f10, Float f11, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            f10 = null;
        }
        if ((i11 & 16) != 0) {
            f11 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = R.color.transparent;
        }
        widgetUtil.setItemBgAndRadiusV2(item, context, viewGroup, f10, f11, i10);
    }

    public final void updateContainerBackground(android.view.View viewGroup, int borderColor, int backgroundColor, int strokeWidth) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        viewGroup.getContext();
        if (viewGroup.getBackground() instanceof GradientDrawable) {
            Drawable background = viewGroup.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.clearColorFilter();
            try {
                gradientDrawable.setColor(backgroundColor);
                gradientDrawable.setStroke(strokeWidth, borderColor);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static /* synthetic */ void setItemBgAndRadiusV2$default(WidgetUtil widgetUtil, Item item, Context context, ViewGroup viewGroup, Float f10, Float f11, Float f12, Float f13, Integer num, Integer num2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            f10 = null;
        }
        if ((i11 & 16) != 0) {
            f11 = null;
        }
        if ((i11 & 32) != 0) {
            f12 = null;
        }
        if ((i11 & 64) != 0) {
            f13 = null;
        }
        if ((i11 & 128) != 0) {
            num = null;
        }
        if ((i11 & 256) != 0) {
            num2 = null;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i10 = R.color.transparent;
        }
        widgetUtil.setItemBgAndRadiusV2(item, context, viewGroup, f10, f11, f12, f13, num, num2, i10);
    }

    public static /* synthetic */ void setItemBgAndRadiusV2$default(WidgetUtil widgetUtil, Item item, Context context, ViewGroup viewGroup, Float f10, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            f10 = null;
        }
        widgetUtil.setItemBgAndRadiusV2(item, context, viewGroup, f10, i10, i11, (i13 & 64) != 0 ? R.color.transparent : i12);
    }

    public final void updateContainerBackground(android.view.View viewGroup, SFBgColor bgColorModel, SFBorderColor borderColorModel, Integer strokeWidth) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(bgColorModel, "bgColorModel");
        Intrinsics.checkNotNullParameter(borderColorModel, "borderColorModel");
        SFPaletteUtility.setSfBgColor(viewGroup, bgColorModel);
        SFPaletteUtility.setSfBorderColor(viewGroup, borderColorModel, strokeWidth != null ? Float.valueOf(strokeWidth.intValue()) : null);
    }

    public final void setBorderColor(View view, Context context, Group parentLayout) {
        MetaLayout metaLayout;
        MetaLayout metaLayout2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
        String str = null;
        int parsedColor = SFSColorUtils.getParsedColor((view == null || (metaLayout2 = view.getmMetaLayout()) == null) ? null : metaLayout2.getBgColor(), context, defaultBGColor);
        if (view != null && (metaLayout = view.getmMetaLayout()) != null) {
            str = metaLayout.getmBoundaryColor();
        }
        parentLayout.setBackground(getWidgetBackground(context, SFSColorUtils.getParsedColor(str, context, defaultBorderColor), parsedColor, 1));
    }

    public final void setItemBgAndRadiusV2(Item item, Context context, ViewGroup viewGroup, Float radius, int strokeWidth, int strokeColor, int itemBGColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        setItemBgAndRadiusV2(item, context, viewGroup, radius, radius, radius, radius, Integer.valueOf(strokeWidth), Integer.valueOf(strokeColor), itemBGColor);
    }
}
