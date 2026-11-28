package net.one97.storefront.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.view.decoration.GridI4xnDecoration;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.view.decoration.ItemMarginDecorationWithDifferentSpacing;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\bN\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0012\u0010S\u001a\u00020\u00122\b\u0010T\u001a\u0004\u0018\u00010UH\u0007J\u0018\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010]\u001a\u00020[2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u0005J\u0018\u0010a\u001a\u00020[2\u0006\u0010b\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010c\u001a\u00020[2\u0006\u0010b\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0007J\u0010\u0010h\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0007J\u0018\u0010i\u001a\u00020[2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020\u0012H\u0007J\u000e\u0010m\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u0012J\u0006\u0010o\u001a\u00020\u0012J\u001c\u0010p\u001a\u00020\u00122\b\u0010q\u001a\u0004\u0018\u00010r2\b\u0010T\u001a\u0004\u0018\u00010UH\u0007J\u0018\u0010s\u001a\u00020[2\u0006\u0010t\u001a\u00020r2\u0006\u0010^\u001a\u00020uH\u0007J \u0010v\u001a\u00020[2\u0006\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020k2\u0006\u0010z\u001a\u00020\u0005H\u0007J$\u0010{\u001a\u00020[2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010~\u001a\u0004\u0018\u00010\u0010H\u0007J\u0010\u0010\u007f\u001a\u00020[2\b\u0010|\u001a\u0004\u0018\u00010}J\u001c\u0010\u0080\u0001\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0007\u0010\u0081\u0001\u001a\u00020\u001aH\u0007J\u001a\u0010\u0082\u0001\u001a\u00020[2\u0007\u0010\u0083\u0001\u001a\u00020x2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\u0084\u0001\u001a\u00020[2\u0007\u0010\u0083\u0001\u001a\u00020_2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0013\u0010\u0085\u0001\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J%\u0010\u0086\u0001\u001a\u00020[2\b\u0010~\u001a\u0004\u0018\u00010\u00102\b\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001a\u0010\u0087\u0001\u001a\u00020[2\u0007\u0010\u0088\u0001\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J*\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n2\b\u0010^\u001a\u0004\u0018\u00010u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0007J(\u0010\u008b\u0001\u001a\u00020[2\u0006\u0010~\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u008c\u0001\u001a\u0004\u0018\u00010\nH\u0007J0\u0010\u008d\u0001\u001a\u00020[2\u0006\u0010~\u001a\u00020\u00102\b\u0010^\u001a\u0004\u0018\u00010u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u008e\u0001\u001a\u00020[2\u0007\u0010\u008f\u0001\u001a\u00020_H\u0002J\u0013\u0010\u0090\u0001\u001a\u00020\u00052\b\u0010^\u001a\u0004\u0018\u00010uH\u0007J\u0014\u0010\u0091\u0001\u001a\u00020\u00052\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007J1\u0010\u0093\u0001\u001a\u00020[2\u0007\u0010\u008f\u0001\u001a\u00020_2\b\u0010^\u001a\u0004\u0018\u00010u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0007J1\u0010\u0094\u0001\u001a\u00020[2\u0007\u0010\u0095\u0001\u001a\u00020\u00102\b\u0010^\u001a\u0004\u0018\u00010u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0007J\u0017\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0007J)\u0010\u0099\u0001\u001a\u00020\u00052\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0007JO\u0010\u009a\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010x2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010^\u001a\u00020uH\u0007J\u0014\u0010\u009e\u0001\u001a\u00020\u00122\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0002J=\u0010\u009f\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0007J'\u0010 \u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010|\u001a\u0004\u0018\u00010}2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0007J\u001a\u0010¡\u0001\u001a\u00020[2\u0006\u0010|\u001a\u00020}2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0007J\u001a\u0010£\u0001\u001a\u00020[2\u0006\u0010^\u001a\u00020_2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0007J\u0011\u0010¤\u0001\u001a\u00020[2\u0006\u0010^\u001a\u00020_H\u0007J\u0011\u0010¥\u0001\u001a\u00020[2\u0006\u0010^\u001a\u00020_H\u0007J\u0011\u0010¦\u0001\u001a\u00020[2\u0006\u0010|\u001a\u00020}H\u0007J'\u0010©\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010|\u001a\u0004\u0018\u00010}2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\nH\u0007J\\\u0010ª\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010x2\t\u0010«\u0001\u001a\u0004\u0018\u00010x2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010^\u001a\u0004\u0018\u00010uH\u0007J=\u0010¬\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010«\u0001\u001a\u0004\u0018\u00010x2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010j\u001a\u0004\u0018\u00010kH\u0007J\u001d\u0010\u00ad\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010xH\u0002J\u0012\u0010®\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_H\u0002J\u0013\u0010¯\u0001\u001a\u00020[2\b\u0010j\u001a\u0004\u0018\u00010kH\u0007J&\u0010°\u0001\u001a\u00020[2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0095\u0001\u001a\u00020\u00102\u0007\u0010±\u0001\u001a\u00020\u0012H\u0007J\u001c\u0010²\u0001\u001a\u00020[2\b\u0010|\u001a\u0004\u0018\u00010}2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0007J\u0012\u0010³\u0001\u001a\u00020[2\u0007\u0010\u0095\u0001\u001a\u00020\u0010H\u0002J\u001c\u0010´\u0001\u001a\u00020[2\b\u0010|\u001a\u0004\u0018\u00010}2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0007J)\u0010µ\u0001\u001a\u00020\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J>\u0010¶\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007J\u001f\u0010·\u0001\u001a\u00020\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0007J>\u0010¸\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007JQ\u0010¹\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010»\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010¼\u0001\u001a\u00020\u00052\n\b\u0002\u0010T\u001a\u0004\u0018\u00010UH\u0007J)\u0010½\u0001\u001a\u00020\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007JT\u0010¾\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\t\u0010¿\u0001\u001a\u0004\u0018\u00010_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007J^\u0010À\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010»\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010¼\u0001\u001a\u00020\u00052\n\b\u0002\u0010T\u001a\u0004\u0018\u00010U2\u000b\b\u0002\u0010Á\u0001\u001a\u0004\u0018\u00010_H\u0007J'\u0010Â\u0001\u001a\u00020[2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J)\u0010Ã\u0001\u001a\u00020\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J>\u0010Ä\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007Jb\u0010Å\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0007\u0010Æ\u0001\u001a\u00020\u00122\u0007\u0010Ç\u0001\u001a\u00020\u00122\u0007\u0010È\u0001\u001a\u00020\u00122\u0007\u0010É\u0001\u001a\u00020\u00052\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0002J\u0012\u0010Ê\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_H\u0002JQ\u0010Ë\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\u0010»\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010¼\u0001\u001a\u00020\u00052\n\b\u0002\u0010T\u001a\u0004\u0018\u00010UH\u0007J&\u0010Ì\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J/\u0010Í\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0007\u0010Î\u0001\u001a\u00020\u0012H\u0002J&\u0010Ï\u0001\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010_2\u0007\u0010¢\u0001\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010Ð\u0001\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010_2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0007J\"\u0010Ñ\u0001\u001a\u00020[2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020\u00122\u0007\u0010Ò\u0001\u001a\u00020\u0012H\u0007J\u0013\u0010Ó\u0001\u001a\u00020[2\b\u0010j\u001a\u0004\u0018\u00010kH\u0007J\u001e\u0010Ô\u0001\u001a\u00020\u00052\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J>\u0010Õ\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007J$\u0010Ö\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010×\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010Ø\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010Ù\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010Ú\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010Û\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002JI\u0010Ü\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\t\u0010Ý\u0001\u001a\u0004\u0018\u00010}2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010ß\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010T\u001a\u0004\u0018\u00010UH\u0007J/\u0010à\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0007\u0010Î\u0001\u001a\u00020\u001aH\u0002J)\u0010á\u0001\u001a\u00020\u00052\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J=\u0010â\u0001\u001a\u00020[2\u0007\u0010º\u0001\u001a\u00020_2\t\u0010Ý\u0001\u001a\u0004\u0018\u00010}2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\b\u0002\u0010¼\u0001\u001a\u00020\u00052\t\b\u0002\u0010ã\u0001\u001a\u00020\u0005H\u0007J>\u0010ä\u0001\u001a\u00020[2\t\u0010å\u0001\u001a\u0004\u0018\u00010_2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\t\b\u0002\u0010æ\u0001\u001a\u00020\u0005H\u0007J$\u0010ç\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010è\u0001\u001a\u00020\u00052\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\nH\u0007J\u001b\u0010é\u0001\u001a\u00020\u00122\u0007\u0010æ\u0001\u001a\u00020\u00052\u0007\u0010ê\u0001\u001a\u00020\u0005H\u0007J\u001b\u0010ë\u0001\u001a\u00020\u00122\u0007\u0010æ\u0001\u001a\u00020\u00052\u0007\u0010ì\u0001\u001a\u00020\u0005H\u0007J9\u0010í\u0001\u001a\u00020[2\t\u0010î\u0001\u001a\u0004\u0018\u00010_2\b\u0010j\u001a\u0004\u0018\u00010k2\u0007\u0010æ\u0001\u001a\u00020\u00052\u0007\u0010ê\u0001\u001a\u00020\u00052\u0007\u0010ì\u0001\u001a\u00020\u0005H\u0007J*\u0010ï\u0001\u001a\u00020[2\t\u0010ð\u0001\u001a\u0004\u0018\u00010_2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010_2\t\u0010ò\u0001\u001a\u0004\u0018\u00010_H\u0007J\u001e\u0010ì\u0001\u001a\u00020\u00052\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J$\u0010ó\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J-\u0010ô\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\u0006\u0010^\u001a\u00020u2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0002J>\u0010õ\u0001\u001a\u00020[2\u0007\u0010\u009b\u0001\u001a\u00020_2\b\u0010j\u001a\u0004\u0018\u00010k2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000b\b\u0002\u0010\u0092\u0001\u001a\u0004\u0018\u00010uH\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u0013\u001a\u00020\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u000e\u0010\u001f\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b/\u0010\u0016R\u001b\u00101\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0018\u001a\u0004\b2\u0010\u0016R\u001b\u00104\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b5\u0010\u0016R\u001b\u00107\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b8\u0010\u0016R\u001b\u0010:\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b;\u0010\u0016R\u000e\u0010=\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010>\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0018\u001a\u0004\b?\u0010\u0016R!\u0010A\u001a\u00020\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bD\u0010\u0018\u0012\u0004\bB\u0010\u0003\u001a\u0004\bC\u0010\u0016R\u001b\u0010E\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\u0018\u001a\u0004\bF\u0010\u0016R\u000e\u0010H\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010§\u0001\u001a\u00030¨\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ö\u0001"}, d2 = {"Lnet/one97/storefront/utils/HomeRevampV3;", "", "<init>", "()V", "isV2", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "HomeRevampBorderWidgets", "", "", "getHomeRevampBorderWidgets", "()Ljava/util/Set;", "input4xnTagEnabled", "type", "llGroupGrid", "Landroid/widget/TextView;", "WIDGET_CORNER_RADIUS_DP", "", "WIDGET_CORNER_RADIUS", "getWIDGET_CORNER_RADIUS$annotations", "getWIDGET_CORNER_RADIUS", "()I", "WIDGET_CORNER_RADIUS$delegate", "Lkotlin/Lazy;", "TITLE_TEXT_SIZE", "", "CTA_TEXT_SIZE", "SPACE_TITLE_TOP", "getSPACE_TITLE_TOP", "SPACE_TITLE_TOP$delegate", "VIEW_TAB_TEXT_SIZE", "VIEW_TAB_TEXT_FALLBACK_COLOR_RES", "INLINE_VIEW_TAB_PILL_BG_FALLBACK_RES", "V1_NEW_TITLE_TOP_DP", "V1_NEW_TITLE_TO_CONTENT_GAP_DP", "V1_NEW_RV_BOTTOM_PADDING_DP", "V1_NEW_RV_SIDE_PADDING_DP", "V1_NEW_ROOT_VERTICAL_MARGIN_DP", "V1_NEW_CONTENT_INSET_DP", "V1_NEW_ITEM_CORNER_RADIUS_DP", "V1_NEW_COMPACT_ITEM_SPACING_DP", "BORDERED_ROOT_VERTICAL_MARGIN_DP", "GRID_ITEM_GAP_DP", "HEADER_ICON_SIZE_DP", "ITEM_SUBTITLE_TEXT_SIZE", "SPACE_TITLE_BOTTOM", "getSPACE_TITLE_BOTTOM", "SPACE_TITLE_BOTTOM$delegate", "SPACE_TITLE_START", "getSPACE_TITLE_START", "SPACE_TITLE_START$delegate", "LEFT_RIGHT_MARGIN_V3", "getLEFT_RIGHT_MARGIN_V3", "LEFT_RIGHT_MARGIN_V3$delegate", "TOP_BOTTOM_MARGIN_V3", "getTOP_BOTTOM_MARGIN_V3", "TOP_BOTTOM_MARGIN_V3$delegate", "GRID_CONTENT_H_MARGIN", "getGRID_CONTENT_H_MARGIN", "GRID_CONTENT_H_MARGIN$delegate", "INPUT_4XN_TITLE_TO_CONTENT_GAP_DP", "SPACE_GRID_TITLE_TOP_INPUT_4XN", "getSPACE_GRID_TITLE_TOP_INPUT_4XN", "SPACE_GRID_TITLE_TOP_INPUT_4XN$delegate", "SPACE_GRID_TITLE_TOP", "getSPACE_GRID_TITLE_TOP$annotations", "getSPACE_GRID_TITLE_TOP", "SPACE_GRID_TITLE_TOP$delegate", "SPACE_WIDGET_PADDING_BOTTOM", "getSPACE_WIDGET_PADDING_BOTTOM", "SPACE_WIDGET_PADDING_BOTTOM$delegate", "BANNER_2XN_CELL_WIDTH_DP", "BANNER_2XN_CELL_HEIGHT_DP", "BANNER_2XN_SPAN", "BANNER_3XN_SPAN", "C1_SQUARE_BANNER_SPAN", "CAROUSEL_1_ITEM_SPACING_DP", "LANDSCAPE_CARD_IMAGE_TEXT_GAP_DP", "LANDSCAPE_CARD_TEXT1_SIZE", "SMART_ICON_BTN_ITEM_CORNER_RADIUS_DP", "SMART_ICON_BTN_ICON_SIZE_2XN_DP", "SMART_ICON_BTN_ICON_SIZE_3XN_DP", "smartIconButtonIconSizeDp", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "GRID_ITEM_TEXT_SIZE", "INPUT_4XN_IMAGE_SIZE", "INPUT_4XN_LABEL_TOP_SPACING_DP", "SMART_4XN_IMAGE_SIZE", "setTitleStyle", "", "titleTextView", "setInnerRVSpacings", SFConstants.VIEW, "Landroid/view/View;", "isFixed", "setItemTextStyle", "itemTextView", "setItemTextStyleCustom1", "gridItemDecoration", "Lnet/one97/storefront/view/decoration/GridI4xnDecoration;", "context", "Landroid/content/Context;", "smartCard4xnItemDecoration", "ensureSmartCard4xnItemDecoration", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "spanCount", "getGridTopSpacing", "widgetType", "TITLE_GRID_SPACING", "getBannerCornerRadius", "holder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "applyRevampBorders", "vh", "Lnet/one97/storefront/modal/sfcommon/View;", "applyRevampBordersForBanner", "parentVG", "Landroid/view/ViewGroup;", "viewGroup", "isFullWidthBanner", "adjustVHFor4xnItem", "imageView", "Landroid/widget/ImageView;", "textView", "updateImageViewConstraints", "getWidgetCornerRadius", "defaultValue", "setForeGround", "rootView", "setForeGroundForView", "isHomeRevampV3", "updateHeaderV1ForRevampV3", "setHeaderCtaStyle", "ctaTextView", "inlineViewTabTextColourForV1Revamp", "storefrontUiType", "setInlineViewTabTextStyle", "textColourHex", "bindInlineViewTabTextStyle", "clearInlineViewTabContainerStyle", "container", "shouldShowInlineViewTabV3", "shouldShowHorizontalCarouselViewTab", "sfView", "bindInlineViewTabContainerStyle", "bindInlineViewTabStyle", "viewAll", "bannerNxnLayoutSpec", "Lnet/one97/storefront/utils/BannerNxnLayoutSpec;", "viewType", "shouldApplyBannerNxnV1New", "applyBannerNxnRoot", "root", "parentLayout", "title", "bannerNxnItemGapPx", "clearBannerNxnRoot", "applyBannerNxnCell", "clipBannerNxnImageCorners", "cornerRadiusDp", "clipToUniformCornerRadius", "applyInterstitialAllCorners", "applyInterstitialTopCorners", "applyInterstitialCloseIcon", "outlineInvalidationListener", "Landroid/view/View$OnLayoutChangeListener;", "clearBannerNxnCell", "applyPortrait3xnRoot", "headerRow", "clearPortrait3xnRoot", "applyV3RootOuterMargins", "clearV3RootOuterMargins", "clearDifferentSpacingItemDecoration", "centerCtaOnTitle", "endInsetPx", "clipImageCorners", "resetCtaToXml", "clipImageCornersPostLayout", "isCarousel1V1New", "applyCarousel1Root", "isComboCarouselV1New", "applyComboCarouselRoot", "applyCarousel1Cell", "itemView", "parentType", "isLastItem", "isCarousel2V1New", "applyCarousel2Root", "parentContainer", "applyCarousel2Cell", "separatorView", "applyCarousel1ImagePlaceholder", "isLandscapeCardCarouselV1New", "applyLandscapeCardCarouselRoot", "applyHorizontalCarouselRoot", "titleTopDp", "titleToRvGapDp", "rvBottomDp", "applyCta", "hideUnusedHorizontalCarouselChrome", "applyLandscapeCardCarouselCell", "applyLandscapeCardItemBackground", "applyOffset2WeakItemBackground", "cornerRadiusPx", "applyThemedItemRipple", "clipViewCorners", "ensureBannerNxnItemGap", "gapPx", "clearBannerNxnItemGap", "isSmartIconButtonV1New", "applySmartIconButtonRoot", "applySmartIconButtonRootChrome", "applyCarousel1RootChrome", "applyComboCarouselRootChrome", "applyCarousel2RootChrome", "applyLandscapeCardCarouselRootChrome", "applyVmDrivenSquareRootChrome", "applySmartIconButtonCell", "iconView", "nameView", "titleView", "applySmartIconButtonItemBackground", "isSmartIconListV1New", "applySmartIconListCell", "isLastRow", "applySmartIconListRoot", SFAsyncDataSourceManager.DESTINATION_HEADER, "hasTitle", "applySmartIconListRootChrome", "hasRenderable4xnTitle", "smartIcon4xnGridRvTopMarginPx", "isInput4xn", "smartIcon4xnExpandGoneTopMarginPx", "isSmartCard4xnV1New", "applySmartIcon4xnTitleGoneSpacing", "expandGroup", "hideLegacySmartIconListHeaders", "legacyHeader", "viewName", "subtitle", "applySmartCard4xnRootChrome", "applyVmDrivenRoundedRootChrome", "applySmartCard4xnRoot", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeRevampV3 {
    public static final int BANNER_2XN_CELL_HEIGHT_DP = 164;
    public static final int BANNER_2XN_CELL_WIDTH_DP = 168;
    public static final int BANNER_2XN_SPAN = 2;
    public static final int BANNER_3XN_SPAN = 3;
    public static final int BORDERED_ROOT_VERTICAL_MARGIN_DP = 8;
    public static final int C1_SQUARE_BANNER_SPAN = 1;
    public static final int CAROUSEL_1_ITEM_SPACING_DP = 12;
    public static final float CTA_TEXT_SIZE = 12.0f;
    public static final int GRID_ITEM_GAP_DP = 8;
    public static final float GRID_ITEM_TEXT_SIZE = 12.0f;
    public static final int HEADER_ICON_SIZE_DP = 24;
    public static final float INPUT_4XN_IMAGE_SIZE = 48.0f;
    public static final int INPUT_4XN_LABEL_TOP_SPACING_DP = 14;
    public static final int INPUT_4XN_TITLE_TO_CONTENT_GAP_DP = 20;
    public static final float ITEM_SUBTITLE_TEXT_SIZE = 14.0f;
    public static final int LANDSCAPE_CARD_IMAGE_TEXT_GAP_DP = 12;
    public static final float LANDSCAPE_CARD_TEXT1_SIZE = 16.0f;
    public static final float SMART_4XN_IMAGE_SIZE = 32.0f;
    public static final int SMART_ICON_BTN_ICON_SIZE_2XN_DP = 36;
    public static final int SMART_ICON_BTN_ICON_SIZE_3XN_DP = 28;
    public static final int SMART_ICON_BTN_ITEM_CORNER_RADIUS_DP = 16;
    public static final float TITLE_TEXT_SIZE = 20.0f;
    public static final int V1_NEW_COMPACT_ITEM_SPACING_DP = 8;
    public static final int V1_NEW_CONTENT_INSET_DP = 16;
    public static final int V1_NEW_ITEM_CORNER_RADIUS_DP = 24;
    public static final int V1_NEW_ROOT_VERTICAL_MARGIN_DP = 0;
    public static final int V1_NEW_RV_BOTTOM_PADDING_DP = 16;
    public static final int V1_NEW_RV_SIDE_PADDING_DP = 12;
    public static final int V1_NEW_TITLE_TOP_DP = 16;
    public static final int V1_NEW_TITLE_TO_CONTENT_GAP_DP = 12;
    public static final float VIEW_TAB_TEXT_SIZE = 14.0f;
    public static final int WIDGET_CORNER_RADIUS_DP = 18;
    public static final HomeRevampV3 INSTANCE = new HomeRevampV3();
    private static final Set<String> HomeRevampBorderWidgets = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, ViewHolderFactory.CAROUSEL_PORTRAIT_SMALL, ViewHolderFactory.TYPE_CAROUSEL_TICKER, ViewHolderFactory.JOURNEY_WIDGET, ViewHolderFactory.TYPE_REFERRAL_CONTACT_WIDGET, ViewHolderFactory.TYPE_LIST_SMALL_TI, ViewHolderFactory.TYPE_SHORTCUT_WIDGET, ViewHolderFactory.TYPE_CAROUSEL_4, ViewHolderFactory.TYPE_PORTRAIT_3XN, ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN, ViewHolderFactory.TYPE_LIST_BIG, ViewHolderFactory.TYPE_LINE_LINK_DISPLAY, ViewHolderFactory.TYPE_BANNER_3XN, ViewHolderFactory.TYPE_BANNER_2XN, ViewHolderFactory.TYPE_C1_SQUARE_BANNER, ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, ViewHolderFactory.TYPE_SMART_ICON_LIST, "carousel-1"});

    /* JADX INFO: renamed from: WIDGET_CORNER_RADIUS$delegate, reason: from kotlin metadata */
    private static final Lazy WIDGET_CORNER_RADIUS = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.WIDGET_CORNER_RADIUS_delegate$lambda$2());
        }
    });

    /* JADX INFO: renamed from: SPACE_TITLE_TOP$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_TITLE_TOP = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_TITLE_TOP_delegate$lambda$3());
        }
    });
    public static final int VIEW_TAB_TEXT_FALLBACK_COLOR_RES = R.color.blue;
    public static final int INLINE_VIEW_TAB_PILL_BG_FALLBACK_RES = R.color.widget_bg_color_regular;

    /* JADX INFO: renamed from: SPACE_TITLE_BOTTOM$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_TITLE_BOTTOM = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.O5Z56VT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_TITLE_BOTTOM_delegate$lambda$4());
        }
    });

    /* JADX INFO: renamed from: SPACE_TITLE_START$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_TITLE_START = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.AXWzg4r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_TITLE_START_delegate$lambda$5());
        }
    });

    /* JADX INFO: renamed from: LEFT_RIGHT_MARGIN_V3$delegate, reason: from kotlin metadata */
    private static final Lazy LEFT_RIGHT_MARGIN_V3 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.LEFT_RIGHT_MARGIN_V3_delegate$lambda$6());
        }
    });

    /* JADX INFO: renamed from: TOP_BOTTOM_MARGIN_V3$delegate, reason: from kotlin metadata */
    private static final Lazy TOP_BOTTOM_MARGIN_V3 = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.TOP_BOTTOM_MARGIN_V3_delegate$lambda$7());
        }
    });

    /* JADX INFO: renamed from: GRID_CONTENT_H_MARGIN$delegate, reason: from kotlin metadata */
    private static final Lazy GRID_CONTENT_H_MARGIN = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.GRID_CONTENT_H_MARGIN_delegate$lambda$8());
        }
    });

    /* JADX INFO: renamed from: SPACE_GRID_TITLE_TOP_INPUT_4XN$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_GRID_TITLE_TOP_INPUT_4XN = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_GRID_TITLE_TOP_INPUT_4XN_delegate$lambda$9());
        }
    });

    /* JADX INFO: renamed from: SPACE_GRID_TITLE_TOP$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_GRID_TITLE_TOP = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_GRID_TITLE_TOP_delegate$lambda$10());
        }
    });

    /* JADX INFO: renamed from: SPACE_WIDGET_PADDING_BOTTOM$delegate, reason: from kotlin metadata */
    private static final Lazy SPACE_WIDGET_PADDING_BOTTOM = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(HomeRevampV3.SPACE_WIDGET_PADDING_BOTTOM_delegate$lambda$11());
        }
    });
    private static final View.OnLayoutChangeListener outlineInvalidationListener = new View.OnLayoutChangeListener() { // from class: net.one97.storefront.utils.Gyx10a
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.invalidateOutline();
        }
    };
    public static final int $stable = 8;

    private HomeRevampV3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GRID_CONTENT_H_MARGIN_delegate$lambda$8() {
        return p497q7.LNd998w.osx7Pl0E(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LEFT_RIGHT_MARGIN_V3_delegate$lambda$6() {
        return p497q7.LNd998w.osx7Pl0E(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_GRID_TITLE_TOP_INPUT_4XN_delegate$lambda$9() {
        return p497q7.LNd998w.osx7Pl0E(20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_GRID_TITLE_TOP_delegate$lambda$10() {
        return p497q7.LNd998w.osx7Pl0E(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_TITLE_BOTTOM_delegate$lambda$4() {
        return p497q7.LNd998w.osx7Pl0E(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_TITLE_START_delegate$lambda$5() {
        return p497q7.LNd998w.osx7Pl0E(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_TITLE_TOP_delegate$lambda$3() {
        return p497q7.LNd998w.osx7Pl0E(20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SPACE_WIDGET_PADDING_BOTTOM_delegate$lambda$11() {
        return p497q7.LNd998w.osx7Pl0E(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TOP_BOTTOM_MARGIN_V3_delegate$lambda$7() {
        return p497q7.LNd998w.osx7Pl0E(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int WIDGET_CORNER_RADIUS_delegate$lambda$2() {
        return p497q7.LNd998w.osx7Pl0E(18);
    }

    @JvmStatic
    public static final void adjustVHFor4xnItem(String type, ImageView imageView, TextView textView) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, type)) {
            ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(-8);
            }
            ViewGroup.LayoutParams layoutParams2 = textView != null ? textView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(-8);
            }
        }
    }

    @JvmStatic
    public static final void applyBannerNxnCell(View root, ImageView imageView, String viewType) {
        Intrinsics.checkNotNullParameter(root, "root");
        BannerNxnLayoutSpec bannerNxnLayoutSpec = bannerNxnLayoutSpec(viewType);
        if (bannerNxnLayoutSpec == null) {
            return;
        }
        if (bannerNxnLayoutSpec.getZeroItemMargins()) {
            ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = -1;
                marginLayoutParams.setMargins(0, 0, 0, 0);
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                root.setLayoutParams(marginLayoutParams);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
                root.setLayoutParams(layoutParams2);
            }
        }
        ViewGroup.LayoutParams layoutParams3 = imageView != null ? imageView.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams4).width = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = 0;
        layoutParams4.ceTXybVl = "H," + bannerNxnLayoutSpec.getCellWidthDp() + p497q7.SFMiYa.COLON + bannerNxnLayoutSpec.getCellHeightDp();
        layoutParams4.fIz14cTt = 0;
        imageView.setLayoutParams(layoutParams4);
        clipBannerNxnImageCorners(imageView, bannerNxnLayoutSpec.getItemCornerRadiusDp());
    }

    @JvmStatic
    public static final void applyBannerNxnRoot(View root, ViewGroup parentLayout, TextView title, TextView viewAll, RecyclerView recyclerView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        BannerNxnLayoutSpec bannerNxnLayoutSpec = bannerNxnLayoutSpec(view.getType());
        if (bannerNxnLayoutSpec == null) {
            return;
        }
        HomeRevampV3 homeRevampV3 = INSTANCE;
        homeRevampV3.applyV3RootOuterMargins(root, parentLayout);
        if (!bannerNxnLayoutSpec.getHasTitle()) {
            if (recyclerView != null) {
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.setMarginEnd(0);
                    marginLayoutParams.topMargin = 0;
                    recyclerView.setLayoutParams(marginLayoutParams);
                }
                recyclerView.setPadding(0, 0, 0, 0);
                recyclerView.setClipToPadding(true);
                return;
            }
            return;
        }
        int space_title_start = homeRevampV3.getSPACE_TITLE_START();
        int iTITLE_GRID_SPACING = homeRevampV3.TITLE_GRID_SPACING();
        int space_widget_padding_bottom = homeRevampV3.getSPACE_WIDGET_PADDING_BOTTOM();
        if (title != null) {
            homeRevampV3.setTitleStyle(title, customAction);
            title.setMaxLines(1);
            title.setEllipsize(TextUtils.TruncateAt.END);
            ViewGroup.LayoutParams layoutParams2 = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(space_title_start);
                marginLayoutParams2.setMarginEnd(space_title_start);
                marginLayoutParams2.topMargin = space_title_start;
                marginLayoutParams2.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams2);
            }
        }
        if (viewAll != null) {
            bindInlineViewTabStyle(viewAll, view, customAction, SFUtils.getStorefrontUIType(customAction));
            centerCtaOnTitle(title, viewAll, space_title_start);
        }
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
            marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
                marginLayoutParams.setMarginEnd(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
                marginLayoutParams.topMargin = iTITLE_GRID_SPACING;
                recyclerView.setLayoutParams(marginLayoutParams);
            }
            recyclerView.setPadding(0, 0, 0, space_widget_padding_bottom);
            recyclerView.setClipToPadding(true);
            ensureBannerNxnItemGap(recyclerView, bannerNxnLayoutSpec.getSpanCount(), homeRevampV3.bannerNxnItemGapPx(view.getType()));
        }
    }

    @JvmStatic
    public static final void applyCarousel1Cell(View itemView, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applyCarousel1Cell$default(itemView, imageView, customAction, str, str2, z10, null, 64, null);
    }

    public static /* synthetic */ void applyCarousel1Cell$default(View view, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10, Item item, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            item = null;
        }
        applyCarousel1Cell(view, imageView, customAction, str, str2, z10, item);
    }

    private final void applyCarousel1ImagePlaceholder(ImageView imageView, Item item, CustomAction customAction) {
        if (imageView == null) {
            return;
        }
        Drawable customPlaceHolder = item != null ? ClickableRVChildViewHolder.getCustomPlaceHolder(item, imageView.getContext()) : null;
        if (customPlaceHolder != null) {
            imageView.setBackground(customPlaceHolder);
            return;
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.transparent, null, customAction), false, 4, null);
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(24);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(fOsx7Pl0E);
        gradientDrawable.setColor(iResolveColor$default);
        imageView.setBackground(gradientDrawable);
    }

    @JvmStatic
    public static final void applyCarousel1Root(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        Intrinsics.checkNotNullParameter(root, "root");
        INSTANCE.applyHorizontalCarouselRoot(root, recyclerView, title, customAction, 16, 12, 16, true, sfView);
    }

    public static /* synthetic */ void applyCarousel1Root$default(View view, RecyclerView recyclerView, TextView textView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            view2 = null;
        }
        applyCarousel1Root(view, recyclerView, textView, customAction, view2);
    }

    @JvmStatic
    public static final void applyCarousel1RootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    @JvmStatic
    public static final void applyCarousel2Cell(View itemView, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applyCarousel2Cell$default(itemView, imageView, customAction, str, str2, z10, null, null, 192, null);
    }

    public static /* synthetic */ void applyCarousel2Cell$default(View view, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10, Item item, View view2, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            item = null;
        }
        if ((i10 & 128) != 0) {
            view2 = null;
        }
        applyCarousel2Cell(view, imageView, customAction, str, str2, z10, item, view2);
    }

    @JvmStatic
    public static final void applyCarousel2Root(View root, View parentContainer, RecyclerView recyclerView, TextView title, TextView viewAll, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        View view;
        int i10;
        Intrinsics.checkNotNullParameter(root, "root");
        HomeRevampV3 homeRevampV3 = INSTANCE;
        int space_title_start = homeRevampV3.getSPACE_TITLE_START();
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(16);
        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(16);
        int iOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(12);
        int iOsx7Pl0E4 = p497q7.LNd998w.osx7Pl0E(0);
        int left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
        boolean z10 = (sfView == null || TextUtils.isEmpty(sfView.getTitle())) ? false : true;
        boolean zShouldShowHorizontalCarouselViewTab = shouldShowHorizontalCarouselViewTab(sfView);
        View view2 = parentContainer == null ? root : parentContainer;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.topMargin = iOsx7Pl0E4;
            marginLayoutParams.bottomMargin = iOsx7Pl0E4;
            view = view2;
            view.setLayoutParams(marginLayoutParams);
        } else {
            view = view2;
        }
        if (root != view) {
            ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = iOsx7Pl0E4;
                marginLayoutParams2.bottomMargin = iOsx7Pl0E4;
                root.setLayoutParams(marginLayoutParams2);
            }
        }
        if (title != null) {
            title.setVisibility(z10 ? 0 : 8);
            ViewGroup.LayoutParams layoutParams3 = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(space_title_start);
                marginLayoutParams3.setMarginEnd(space_title_start);
                marginLayoutParams3.topMargin = z10 ? iOsx7Pl0E2 : 0;
                i10 = 0;
                marginLayoutParams3.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams3);
            } else {
                i10 = 0;
            }
            title.setPaddingRelative(i10, i10, title.getPaddingEnd(), title.getPaddingBottom());
            if (z10) {
                homeRevampV3.setTitleStyle(title, customAction);
                title.setMaxLines(1);
                title.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        if (viewAll != null) {
            viewAll.setVisibility(zShouldShowHorizontalCarouselViewTab ? 0 : 8);
            if (zShouldShowHorizontalCarouselViewTab) {
                bindInlineViewTabStyle(viewAll, sfView, customAction, "v1");
                viewAll.setMaxLines(1);
                viewAll.setEllipsize(TextUtils.TruncateAt.END);
                if (title == null || !z10) {
                    ViewGroup.LayoutParams layoutParams4 = viewAll.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.setMarginEnd(space_title_start);
                        marginLayoutParams4.topMargin = !z10 ? iOsx7Pl0E2 : 0;
                        marginLayoutParams4.bottomMargin = !z10 ? iOsx7Pl0E3 : 0;
                        viewAll.setLayoutParams(marginLayoutParams4);
                    }
                } else {
                    centerCtaOnTitle(title, viewAll, space_title_start);
                }
            } else {
                ViewGroup.LayoutParams layoutParams5 = viewAll.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.topMargin = 0;
                    marginLayoutParams5.bottomMargin = 0;
                    viewAll.setLayoutParams(marginLayoutParams5);
                }
            }
        }
        if (recyclerView != null) {
            if (z10 || zShouldShowHorizontalCarouselViewTab) {
                iOsx7Pl0E2 = 0;
            }
            if (!z10) {
                iOsx7Pl0E3 = 0;
            }
            float f10 = left_right_margin_v3;
            WidgetUtil.INSTANCE.setWidgetContainerPadding(recyclerView, f10, iOsx7Pl0E2, f10, iOsx7Pl0E);
            recyclerView.setClipToPadding(false);
            ViewGroup.LayoutParams layoutParams6 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            if (marginLayoutParams6 != null) {
                marginLayoutParams6.topMargin = iOsx7Pl0E3;
                recyclerView.setLayoutParams(marginLayoutParams6);
            }
        }
    }

    public static /* synthetic */ void applyCarousel2Root$default(View view, View view2, RecyclerView recyclerView, TextView textView, TextView textView2, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view3, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            view3 = null;
        }
        applyCarousel2Root(view, view2, recyclerView, textView, textView2, customAction, view3);
    }

    @JvmStatic
    public static final void applyCarousel2RootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    @JvmStatic
    public static final void applyComboCarouselRoot(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        Intrinsics.checkNotNullParameter(root, "root");
        HomeRevampV3 homeRevampV3 = INSTANCE;
        homeRevampV3.applyHorizontalCarouselRoot(root, null, title, customAction, 16, 12, 16, false, sfView);
        if (root instanceof ViewGroup) {
            WidgetUtil.INSTANCE.setWidgetContainerPadding((ViewGroup) root, -1.0f, (sfView == null || TextUtils.isEmpty(sfView.getTitle())) ? p497q7.LNd998w.osx7Pl0E(16) : 0.0f, -1.0f, p497q7.LNd998w.osx7Pl0E(16));
        }
        if (recyclerView != null) {
            float left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
            WidgetUtil.INSTANCE.setWidgetContainerPadding(recyclerView, left_right_margin_v3, -1.0f, left_right_margin_v3, -1.0f);
            recyclerView.setClipToPadding(false);
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                recyclerView.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static /* synthetic */ void applyComboCarouselRoot$default(View view, RecyclerView recyclerView, TextView textView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            view2 = null;
        }
        applyComboCarouselRoot(view, recyclerView, textView, customAction, view2);
    }

    @JvmStatic
    public static final void applyComboCarouselRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    public final void applyHorizontalCarouselRoot(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, int titleTopDp, int titleToRvGapDp, int rvBottomDp, boolean applyCta, net.one97.storefront.modal.sfcommon.View sfView) {
        int i10;
        ViewTab viewTab;
        ViewTab viewTab2;
        int space_title_start = getSPACE_TITLE_START();
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(rvBottomDp);
        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(titleTopDp);
        int iOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(titleToRvGapDp);
        int iOsx7Pl0E4 = p497q7.LNd998w.osx7Pl0E(0);
        boolean z10 = (sfView == null || TextUtils.isEmpty(sfView.getTitle())) ? false : true;
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iOsx7Pl0E4;
            marginLayoutParams.bottomMargin = iOsx7Pl0E4;
            root.setLayoutParams(marginLayoutParams);
        }
        if (title != null) {
            ViewGroup.LayoutParams layoutParams2 = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(space_title_start);
                marginLayoutParams2.setMarginEnd(space_title_start);
                marginLayoutParams2.topMargin = z10 ? iOsx7Pl0E2 : 0;
                marginLayoutParams2.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams2);
            }
            title.setPaddingRelative(0, 0, title.getPaddingEnd(), title.getPaddingBottom());
            setTitleStyle(title, customAction);
        }
        if (applyCta) {
            boolean zShouldShowHorizontalCarouselViewTab = shouldShowHorizontalCarouselViewTab(sfView);
            TextView textView = (TextView) root.findViewById(R.id.right_text_view);
            if (textView != null) {
                if (zShouldShowHorizontalCarouselViewTab) {
                    textView.setText((sfView == null || (viewTab2 = sfView.getViewTab()) == null) ? null : viewTab2.getLabel());
                    textView.setVisibility(0);
                    setHeaderCtaStyle(textView, customAction);
                } else {
                    textView.setVisibility(8);
                }
            }
            View viewFindViewById = root.findViewById(R.id.right_icon);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = root.findViewById(R.id.view_tab_image);
            if (viewFindViewById2 != null) {
                if (zShouldShowHorizontalCarouselViewTab) {
                    if (TextUtils.isEmpty((sfView == null || (viewTab = sfView.getViewTab()) == null) ? null : viewTab.getImageUrl())) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                } else {
                    i10 = 8;
                }
                viewFindViewById2.setVisibility(i10);
            }
            View viewFindViewById3 = root.findViewById(R.id.acc_text_right_container);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(zShouldShowHorizontalCarouselViewTab ? 0 : 8);
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.setMarginEnd(space_title_start);
                    if (title != null && title.getId() != -1) {
                        layoutParams4.rjljd6i = title.getId();
                        layoutParams4.q1ORKN = title.getId();
                    }
                    viewFindViewById3.setLayoutParams(layoutParams4);
                }
            }
        }
        View viewFindViewById4 = root.findViewById(R.id.view);
        if (viewFindViewById4 != null) {
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById4.getLayoutParams();
            if (!z10) {
                iOsx7Pl0E3 = 0;
            }
            layoutParams5.height = iOsx7Pl0E3;
            viewFindViewById4.setLayoutParams(layoutParams5);
            if (!z10) {
                viewFindViewById4.setVisibility(8);
            }
        }
        if (recyclerView != null) {
            int left_right_margin_v3 = getLEFT_RIGHT_MARGIN_V3();
            if (z10) {
                iOsx7Pl0E2 = 0;
            }
            float f10 = left_right_margin_v3;
            WidgetUtil.INSTANCE.setWidgetContainerPadding(recyclerView, f10, iOsx7Pl0E2, f10, iOsx7Pl0E);
            recyclerView.setClipToPadding(false);
        }
        hideUnusedHorizontalCarouselChrome(root);
    }

    @JvmStatic
    public static final void applyInterstitialAllCorners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        clipToUniformCornerRadius(view, 24);
        view.addOnLayoutChangeListener(outlineInvalidationListener);
    }

    @JvmStatic
    public static final void applyInterstitialCloseIcon(ImageView imageView) {
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        SFArtifact sFArtifact = SFArtifact.getInstance();
        boolean zIsDarkThemeEnabled = (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? false : communicationListener.isDarkThemeEnabled(imageView.getContext());
        imageView.setImageResource(R.drawable.paytm_v3_close_button);
        imageView.setImageTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), zIsDarkThemeEnabled ? R.color.color_8B8C8C : R.color.color_7E7E7E)));
        imageView.setImageTintMode(PorterDuff.Mode.SRC_IN);
    }

    @JvmStatic
    public static final void applyInterstitialTopCorners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(24);
        if (iOsx7Pl0E <= 0) {
            return;
        }
        final float f10 = iOsx7Pl0E;
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.utils.HomeRevampV3.applyInterstitialTopCorners.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View v10, Outline outline) {
                Intrinsics.checkNotNullParameter(v10, "v");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, v10.getWidth(), v10.getHeight() + iOsx7Pl0E, f10);
            }
        });
        view.setClipToOutline(true);
        view.addOnLayoutChangeListener(outlineInvalidationListener);
    }

    @JvmStatic
    public static final void applyLandscapeCardCarouselCell(View itemView, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applyLandscapeCardCarouselCell$default(itemView, imageView, customAction, str, str2, z10, null, 64, null);
    }

    public static /* synthetic */ void applyLandscapeCardCarouselCell$default(View view, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10, Item item, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            item = null;
        }
        applyLandscapeCardCarouselCell(view, imageView, customAction, str, str2, z10, item);
    }

    @JvmStatic
    public static final void applyLandscapeCardCarouselRoot(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        Intrinsics.checkNotNullParameter(root, "root");
        INSTANCE.applyHorizontalCarouselRoot(root, recyclerView, title, customAction, 16, 12, 16, true, sfView);
    }

    public static /* synthetic */ void applyLandscapeCardCarouselRoot$default(View view, RecyclerView recyclerView, TextView textView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            view2 = null;
        }
        applyLandscapeCardCarouselRoot(view, recyclerView, textView, customAction, view2);
    }

    @JvmStatic
    public static final void applyLandscapeCardCarouselRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    private final void applyLandscapeCardItemBackground(View itemView, Item item, CustomAction customAction) {
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(24);
        itemView.setClipToOutline(false);
        itemView.setOutlineProvider(null);
        applyOffset2WeakItemBackground(itemView, item, customAction, iOsx7Pl0E);
    }

    private final void applyOffset2WeakItemBackground(View itemView, Item item, CustomAction customAction, int cornerRadiusPx) {
        int iELbhX59K;
        Item.LayoutData layout;
        Item.LayoutData layout2;
        Item.LayoutData layout3;
        String gradientAlignment = null;
        String borderColor = (item == null || (layout3 = item.getLayout()) == null) ? null : layout3.getBorderColor();
        boolean zIsEmpty = TextUtils.isEmpty(borderColor);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] itemGradientColorArray = widgetUtil.getItemGradientColorArray(item, context);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_OFFSET_2_WEAK, R.color.sf_white, (item == null || (layout2 = item.getLayout()) == null) ? null : layout2.getBgColor(), customAction), false, 4, null);
        if (zIsEmpty) {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), R.color.transparent);
        } else {
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iELbhX59K = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, R.color.transparent, borderColor, customAction), false, 4, null);
        }
        int iOsx7Pl0E = zIsEmpty ? 0 : p497q7.LNd998w.osx7Pl0E(1);
        Context context4 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        if (item != null && (layout = item.getLayout()) != null) {
            gradientAlignment = layout.getGradientAlignment();
        }
        int i10 = iELbhX59K;
        GradientDrawable customBackground = widgetUtil.getCustomBackground(context4, iResolveColor$default, cornerRadiusPx, i10, iOsx7Pl0E, itemGradientColorArray, widgetUtil.getGradientOrientationAlignment(gradientAlignment));
        if (!zIsEmpty && itemGradientColorArray != null) {
            customBackground.setStroke(iOsx7Pl0E, i10);
        }
        itemView.setBackground(customBackground);
    }

    @JvmStatic
    public static final void applyPortrait3xnRoot(View root, ViewGroup parentLayout, ViewGroup headerRow, TextView title, TextView viewAll, RecyclerView recyclerView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(root, "root");
        HomeRevampV3 homeRevampV3 = INSTANCE;
        homeRevampV3.applyV3RootOuterMargins(root, parentLayout);
        int space_title_start = homeRevampV3.getSPACE_TITLE_START();
        boolean zIsEmpty = TextUtils.isEmpty(view != null ? view.getTitle() : null);
        int iTITLE_GRID_SPACING = homeRevampV3.TITLE_GRID_SPACING();
        int space_widget_padding_bottom = !zIsEmpty ? homeRevampV3.getSPACE_WIDGET_PADDING_BOTTOM() : homeRevampV3.TITLE_GRID_SPACING();
        if (headerRow instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) headerRow;
            linearLayout.setGravity(16);
            linearLayout.setClipChildren(false);
            linearLayout.setPaddingRelative(0, !zIsEmpty ? space_title_start : 0, 0, 0);
        }
        ViewGroup.LayoutParams layoutParams = headerRow != null ? headerRow.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            headerRow.setLayoutParams(marginLayoutParams);
        }
        if (title != null && !zIsEmpty) {
            homeRevampV3.setTitleStyle(title, customAction);
            title.setMaxLines(1);
            title.setEllipsize(TextUtils.TruncateAt.END);
            title.setIncludeFontPadding(true);
            ViewGroup.LayoutParams layoutParams2 = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(space_title_start);
                marginLayoutParams2.setMarginEnd(space_title_start);
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams2);
            }
            title.setPaddingRelative(0, 0, 0, 0);
        }
        if (viewAll != null && !zIsEmpty) {
            bindInlineViewTabStyle(viewAll, view, customAction, SFUtils.getStorefrontUIType(customAction));
            ViewTab viewTab = view != null ? view.getViewTab() : null;
            boolean z10 = (viewTab == null || (TextUtils.isEmpty(viewTab.getBgColor()) && TextUtils.isEmpty(viewTab.getBorderColor()))) ? false : true;
            ViewGroup.LayoutParams layoutParams3 = viewAll.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.height = -2;
                layoutParams4.gravity = 16;
                viewAll.setLayoutParams(layoutParams3);
            } else if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).height = -2;
                viewAll.setLayoutParams(layoutParams3);
            }
            viewAll.setMinHeight(z10 ? p497q7.LNd998w.osx7Pl0E(24) : 0);
            viewAll.setIncludeFontPadding(true);
            centerCtaOnTitle(title, viewAll, space_title_start);
        }
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams5 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
                marginLayoutParams3.setMarginEnd(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
                marginLayoutParams3.topMargin = iTITLE_GRID_SPACING;
                marginLayoutParams3.bottomMargin = 0;
                recyclerView.setLayoutParams(marginLayoutParams3);
            }
            recyclerView.setPadding(0, 0, 0, space_widget_padding_bottom);
            recyclerView.setClipToPadding(true);
            clearDifferentSpacingItemDecoration(recyclerView);
            ensureBannerNxnItemGap(recyclerView, 3, homeRevampV3.TITLE_GRID_SPACING());
        }
    }

    @JvmStatic
    public static final void applyRevampBorders(SFBaseViewHolder vh2, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(vh2, "vh");
        Intrinsics.checkNotNullParameter(view, "view");
        if (INSTANCE.isV2(vh2.getmCustomAction())) {
            return;
        }
        String storefrontUIType = SFUtils.getStorefrontUIType(vh2.getmCustomAction());
        CustomAction customAction = vh2.getmCustomAction();
        if (StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, view.getType(), true) && isSmartIconButtonV1New(storefrontUIType, customAction)) {
            View itemView = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            applySmartIconButtonRootChrome(itemView, view, customAction);
            return;
        }
        if (isLandscapeCardCarouselV1New(view.getType(), storefrontUIType, customAction)) {
            View itemView2 = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            applyLandscapeCardCarouselRootChrome(itemView2, view, customAction);
            return;
        }
        if (isCarousel1V1New(view.getType(), storefrontUIType, customAction)) {
            View itemView3 = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
            applyCarousel1RootChrome(itemView3, view, customAction);
            return;
        }
        if (isCarousel2V1New(view.getType(), storefrontUIType, customAction)) {
            View itemView4 = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
            applyCarousel2RootChrome(itemView4, view, customAction);
            return;
        }
        if (isComboCarouselV1New(view.getType(), storefrontUIType)) {
            View itemView5 = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
            applyComboCarouselRootChrome(itemView5, view, customAction);
            return;
        }
        if (isSmartIconListV1New(view.getType(), storefrontUIType, customAction)) {
            View itemView6 = vh2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
            applySmartIconListRootChrome(itemView6, view, customAction);
            return;
        }
        if (HomeRevampBorderWidgets.contains(view.getType())) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = vh2.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = vh2.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
            int i10 = R.color.white;
            MetaLayout metaLayout = view.getmMetaLayout();
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(bg2, i10, metaLayout != null ? metaLayout.getBgColor() : null, vh2.getmCustomAction()), false, 4, null);
            int widget_corner_radius = getWIDGET_CORNER_RADIUS();
            Context context3 = vh2.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            SFPalette.BORDER border = SFPalette.BORDER.VIEW_BORDER;
            int i11 = R.color.transparent;
            MetaLayout metaLayout2 = view.getmMetaLayout();
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(border, i11, metaLayout2 != null ? metaLayout2.getmBoundaryColor() : null, vh2.getmCustomAction()), false, 4, null);
            Context context4 = vh2.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            vh2.itemView.setBackground(widgetUtil.getCustomBackground(context, iResolveColor$default, widget_corner_radius, iResolveColor$default2, 1, WidgetUtil.getGradientColorArray(view, context4), widgetUtil.getGradientOrientation(view.getmMetaLayout())));
        }
    }

    @JvmStatic
    public static final void applyRevampBordersForBanner(ViewGroup parentVG, RecyclerView viewGroup, boolean isFullWidthBanner) {
        Intrinsics.checkNotNullParameter(parentVG, "parentVG");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        HomeRevampV3 homeRevampV3 = INSTANCE;
        widgetUtil.setWidgetContainerPadding(parentVG, 0.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), 0.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        widgetUtil.setWidgetContainerPadding(viewGroup, isFullWidthBanner ? 0.0f : homeRevampV3.getLEFT_RIGHT_MARGIN_V3() - parentVG.getResources().getDimension(R.dimen.banner_left_right_margin), 0.0f, isFullWidthBanner ? 0.0f : homeRevampV3.getLEFT_RIGHT_MARGIN_V3() - parentVG.getResources().getDimension(R.dimen.banner_left_right_margin), 0.0f);
        viewGroup.setClipToPadding(false);
    }

    @JvmStatic
    public static final void applySmartCard4xnRoot(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        Intrinsics.checkNotNullParameter(root, "root");
        root.setPadding(0, 0, 0, 0);
        boolean z10 = (sfView == null || TextUtils.isEmpty(sfView.getTitle())) ? false : true;
        if (title != null) {
            title.setVisibility(z10 ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = z10 ? p497q7.LNd998w.osx7Pl0E(16) : 0;
                marginLayoutParams.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams);
            }
            if (z10) {
                title.setMaxLines(1);
                title.setEllipsize(TextUtils.TruncateAt.END);
                INSTANCE.setTitleStyle(title, customAction);
            }
        }
        if (recyclerView != null) {
            HomeRevampV3 homeRevampV3 = INSTANCE;
            int left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
            int iTITLE_GRID_SPACING = z10 ? homeRevampV3.TITLE_GRID_SPACING() : p497q7.LNd998w.osx7Pl0E(16);
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.leftMargin = left_right_margin_v3;
                marginLayoutParams2.rightMargin = left_right_margin_v3;
                marginLayoutParams2.topMargin = iTITLE_GRID_SPACING;
                marginLayoutParams2.bottomMargin = iOsx7Pl0E;
                recyclerView.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    public static /* synthetic */ void applySmartCard4xnRoot$default(View view, RecyclerView recyclerView, TextView textView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            view2 = null;
        }
        applySmartCard4xnRoot(view, recyclerView, textView, customAction, view2);
    }

    @JvmStatic
    public static final void applySmartCard4xnRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenRoundedRootChrome(root, view, customAction, 24);
    }

    @JvmStatic
    public static final void applySmartIcon4xnTitleGoneSpacing(View expandGroup, RecyclerView recyclerView, boolean hasTitle, boolean isInput4xn, boolean isSmartCard4xnV1New) {
        ViewGroup.LayoutParams layoutParams = expandGroup != null ? expandGroup.getLayoutParams() : null;
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).c1pvtY = smartIcon4xnExpandGoneTopMarginPx(hasTitle, isSmartCard4xnV1New);
            expandGroup.setLayoutParams(layoutParams);
        }
        if (recyclerView == null || isSmartCard4xnV1New) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.topMargin = smartIcon4xnGridRvTopMarginPx(hasTitle, isInput4xn);
        recyclerView.setLayoutParams(marginLayoutParams);
    }

    @JvmStatic
    public static final void applySmartIconButtonCell(View itemView, ImageView iconView, TextView nameView, TextView titleView, CustomAction customAction, Item item) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        INSTANCE.applySmartIconButtonItemBackground(itemView, item, customAction, p497q7.LNd998w.osx7Pl0E(16));
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
        itemView.setPadding(iOsx7Pl0E, iOsx7Pl0E, iOsx7Pl0E, iOsx7Pl0E);
        applyThemedItemRipple(itemView, 16, customAction);
        if (iconView != null) {
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(smartIconButtonIconSizeDp(item));
            ViewGroup.LayoutParams layoutParams = iconView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iOsx7Pl0E2;
                layoutParams.height = iOsx7Pl0E2;
                iconView.setLayoutParams(layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = iconView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                iconView.setLayoutParams(marginLayoutParams);
            }
        }
        if (nameView != null) {
            nameView.setTextSize(1, 12.0f);
            ExtensionUtils.INSTANCE.setCustomFont(nameView, nameView.getContext(), SFConstants.INTER_MEDIUM);
            SFPaletteUtility.setSfTextColor(nameView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, null, customAction));
        }
        if (titleView != null) {
            titleView.setTextSize(1, 12.0f);
            ExtensionUtils.INSTANCE.setCustomFont(titleView, titleView.getContext(), SFConstants.INTER_REGULAR);
            SFPaletteUtility.setSfTextColor(titleView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_8A101010, null, customAction));
        }
        View viewFindViewById = itemView.findViewById(R.id.acc_smart_rl);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(p497q7.LNd998w.osx7Pl0E(8));
                marginLayoutParams2.setMarginEnd(0);
                viewFindViewById.setLayoutParams(marginLayoutParams2);
            }
        }
        View viewFindViewById2 = itemView.findViewById(R.id.tv_label);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setElevation(p497q7.LNd998w.osx7Pl0E(1));
            viewFindViewById2.bringToFront();
        }
    }

    public static /* synthetic */ void applySmartIconButtonCell$default(View view, ImageView imageView, TextView textView, TextView textView2, CustomAction customAction, Item item, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            item = null;
        }
        applySmartIconButtonCell(view, imageView, textView, textView2, customAction, item);
    }

    private final void applySmartIconButtonItemBackground(View itemView, Item item, CustomAction customAction, float cornerRadiusPx) {
        applyOffset2WeakItemBackground(itemView, item, customAction, (int) cornerRadiusPx);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    public static final void applySmartIconButtonRoot(View root, RecyclerView recyclerView, TextView title, CustomAction customAction, net.one97.storefront.modal.sfcommon.View sfView) {
        ViewTab viewTab;
        Intrinsics.checkNotNullParameter(root, "root");
        HomeRevampV3 homeRevampV3 = INSTANCE;
        int space_title_start = homeRevampV3.getSPACE_TITLE_START();
        int space_title_bottom = homeRevampV3.getSPACE_TITLE_BOTTOM();
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(16);
        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(12);
        root.setPadding(0, 0, 0, 0);
        boolean z10 = true;
        boolean z11 = (sfView == null || TextUtils.isEmpty(sfView.getTitle())) ? false : true;
        if ((sfView == null || !sfView.isValidVewAllData()) && (sfView == null || !sfView.isShowOnlyViewAllData())) {
            z10 = false;
        }
        if (title != null) {
            title.setVisibility(z11 ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(space_title_start);
                marginLayoutParams.setMarginEnd(space_title_start);
                marginLayoutParams.topMargin = z11 ? iOsx7Pl0E : 0;
                marginLayoutParams.bottomMargin = z11 ? iOsx7Pl0E2 : 0;
                title.setLayoutParams(marginLayoutParams);
            }
            title.setPaddingRelative(0, 0, title.getPaddingEnd(), title.getPaddingBottom());
            if (z11) {
                homeRevampV3.setTitleStyle(title, customAction);
            }
        }
        TextView textView = (TextView) root.findViewById(R.id.viewAll);
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
            if (z10) {
                textView.setText((sfView == null || (viewTab = sfView.getViewTab()) == null) ? null : viewTab.getLabel());
                homeRevampV3.setHeaderCtaStyle(textView, customAction);
            }
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginEnd(space_title_start);
                textView.setLayoutParams(marginLayoutParams2);
            }
        }
        View viewFindViewById = root.findViewById(R.id.header_row);
        if (viewFindViewById != null) {
            if (viewFindViewById instanceof LinearLayout) {
                ((LinearLayout) viewFindViewById).setGravity(8388629);
            }
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = (z11 || !z10) ? 0 : iOsx7Pl0E;
                if (z11 || !z10) {
                    iOsx7Pl0E2 = 0;
                }
                marginLayoutParams3.bottomMargin = iOsx7Pl0E2;
                viewFindViewById.setLayoutParams(marginLayoutParams3);
            }
        }
        if (recyclerView != null) {
            int left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
            if (z11 || z10) {
                iOsx7Pl0E = 0;
            }
            float f10 = left_right_margin_v3;
            WidgetUtil.INSTANCE.setWidgetContainerPadding(recyclerView, f10, iOsx7Pl0E, f10, space_title_bottom);
            recyclerView.setClipToPadding(false);
        }
    }

    public static /* synthetic */ void applySmartIconButtonRoot$default(View view, RecyclerView recyclerView, TextView textView, CustomAction customAction, net.one97.storefront.modal.sfcommon.View view2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            view2 = null;
        }
        applySmartIconButtonRoot(view, recyclerView, textView, customAction, view2);
    }

    @JvmStatic
    public static final void applySmartIconButtonRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    @JvmStatic
    public static final void applySmartIconListCell(View itemView, ImageView imageView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applySmartIconListCell$default(itemView, imageView, customAction, false, false, 24, null);
    }

    public static /* synthetic */ void applySmartIconListCell$default(View view, ImageView imageView, CustomAction customAction, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        applySmartIconListCell(view, imageView, customAction, z10, z11);
    }

    @JvmStatic
    public static final void applySmartIconListRoot(View header, TextView title, RecyclerView recyclerView, CustomAction customAction, boolean hasTitle) {
        if (header != null) {
            if (hasTitle) {
                header.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = header.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(16);
                    header.setLayoutParams(marginLayoutParams);
                }
                header.setPaddingRelative(header.getPaddingStart(), header.getPaddingTop(), header.getPaddingEnd(), 0);
            } else {
                header.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = header.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = 0;
                    header.setLayoutParams(marginLayoutParams2);
                }
            }
        }
        if (title != null && hasTitle) {
            title.setIncludeFontPadding(false);
            ViewGroup.LayoutParams layoutParams3 = title.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.q1ORKN = -1;
                title.setLayoutParams(layoutParams4);
            }
            INSTANCE.setTitleStyle(title, customAction);
        }
        if (recyclerView != null) {
            HomeRevampV3 homeRevampV3 = INSTANCE;
            float left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
            WidgetUtil.INSTANCE.setWidgetContainerPadding(recyclerView, left_right_margin_v3, 0.0f, left_right_margin_v3, homeRevampV3.getSPACE_WIDGET_PADDING_BOTTOM());
            recyclerView.setClipToPadding(false);
            ViewGroup.LayoutParams layoutParams5 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = hasTitle ? p497q7.LNd998w.osx7Pl0E(12) : p497q7.LNd998w.osx7Pl0E(16);
                recyclerView.setLayoutParams(marginLayoutParams3);
            }
        }
    }

    public static /* synthetic */ void applySmartIconListRoot$default(View view, TextView textView, RecyclerView recyclerView, CustomAction customAction, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        applySmartIconListRoot(view, textView, recyclerView, customAction, z10);
    }

    @JvmStatic
    public static final void applySmartIconListRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(view, "view");
        root.setClipToOutline(false);
        root.setOutlineProvider(null);
        INSTANCE.applyVmDrivenSquareRootChrome(root, view, customAction);
    }

    @JvmStatic
    public static final void applyThemedItemRipple(View view, int cornerRadiusDp, CustomAction customAction) {
        if (view == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(cornerRadiusDp)), customAction));
    }

    private final void applyV3RootOuterMargins(View root, ViewGroup parentLayout) {
        ViewGroup viewGroup;
        int left_right_margin_v3 = getLEFT_RIGHT_MARGIN_V3();
        int top_bottom_margin_v3 = getTOP_BOTTOM_MARGIN_V3();
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(left_right_margin_v3);
            marginLayoutParams.setMarginEnd(left_right_margin_v3);
            marginLayoutParams.topMargin = top_bottom_margin_v3;
            marginLayoutParams.bottomMargin = top_bottom_margin_v3;
            root.setLayoutParams(marginLayoutParams);
        }
        if (parentLayout != null) {
            viewGroup = parentLayout;
        } else if (root instanceof ViewGroup) {
            parentLayout = (ViewGroup) root;
            viewGroup = parentLayout;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            WidgetUtil.INSTANCE.setWidgetContainerPadding(viewGroup, 0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private final void applyVmDrivenRoundedRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction, int cornerRadiusDp) {
        int iELbhX59K;
        MetaLayout metaLayout = view.getmMetaLayout();
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context);
        boolean zIsEmpty = TextUtils.isEmpty(metaLayout != null ? metaLayout.getmBoundaryColor() : null);
        int i10 = !zIsEmpty ? 1 : 0;
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.white, metaLayout != null ? metaLayout.getBgColor() : null, customAction), false, 4, null);
        if (zIsEmpty) {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), R.color.transparent);
        } else {
            Context context3 = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iELbhX59K = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_BORDER, R.color.transparent, metaLayout != null ? metaLayout.getmBoundaryColor() : null, customAction), false, 4, null);
        }
        int i11 = iELbhX59K;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context4 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        root.setBackground(widgetUtil.getCustomBackground(context4, iResolveColor$default, p497q7.LNd998w.osx7Pl0E(cornerRadiusDp), i11, i10, gradientColorArray, widgetUtil.getGradientOrientation(metaLayout)));
    }

    private final void applyVmDrivenSquareRootChrome(View root, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        int iELbhX59K;
        MetaLayout metaLayout = view.getmMetaLayout();
        boolean zIsEmpty = TextUtils.isEmpty(metaLayout != null ? metaLayout.getBgColor() : null);
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context);
        boolean zIsEmpty2 = TextUtils.isEmpty(metaLayout != null ? metaLayout.getmBoundaryColor() : null);
        int i10 = !zIsEmpty2 ? 1 : 0;
        if (zIsEmpty && gradientColorArray == null && zIsEmpty2) {
            root.setBackground(null);
            return;
        }
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
        int i11 = R.color.transparent;
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(bg2, i11, metaLayout != null ? metaLayout.getBgColor() : null, customAction), false, 4, null);
        if (zIsEmpty2) {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), i11);
        } else {
            Context context3 = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iELbhX59K = SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_BORDER, i11, metaLayout != null ? metaLayout.getmBoundaryColor() : null, customAction), false, 4, null);
        }
        int i12 = iELbhX59K;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context4 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        root.setBackground(widgetUtil.getCustomBackground(context4, iResolveColor$default, 0, i12, i10, gradientColorArray, widgetUtil.getGradientOrientation(metaLayout)));
    }

    private final int bannerNxnItemGapPx(String viewType) {
        if (StringsKt.equals(ViewHolderFactory.TYPE_BANNER_2XN, viewType, true)) {
            return getGRID_CONTENT_H_MARGIN();
        }
        if (StringsKt.equals(ViewHolderFactory.TYPE_BANNER_3XN, viewType, true)) {
            return TITLE_GRID_SPACING();
        }
        return 0;
    }

    @JvmStatic
    public static final BannerNxnLayoutSpec bannerNxnLayoutSpec(String viewType) {
        if (StringsKt.equals(ViewHolderFactory.TYPE_BANNER_2XN, viewType, true)) {
            return new BannerNxnLayoutSpec(2, 168, BANNER_2XN_CELL_HEIGHT_DP, 24, false, false, 48, null);
        }
        if (StringsKt.equals(ViewHolderFactory.TYPE_BANNER_3XN, viewType, true)) {
            return new BannerNxnLayoutSpec(3, 1, 1, 24, false, false, 48, null);
        }
        if (StringsKt.equals(ViewHolderFactory.TYPE_C1_SQUARE_BANNER, viewType, true)) {
            return new BannerNxnLayoutSpec(1, 1, 1, 18, false, true);
        }
        return null;
    }

    @JvmStatic
    public static final void bindInlineViewTabContainerStyle(View container, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction, String storefrontUiType) {
        Drawable drawableOsx7Pl0E;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(container, "container");
        if (customAction == null || !isHomeRevampV3(customAction)) {
            return;
        }
        boolean z10 = true;
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            ViewTab viewTab = view != null ? view.getViewTab() : null;
            if (viewTab == null) {
                INSTANCE.clearInlineViewTabContainerStyle(container);
                return;
            }
            Context context = container.getContext();
            if (container.getBackground() == null && (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.widget_border)) != null && (drawableMutate = drawableOsx7Pl0E.mutate()) != null) {
                container.setBackground(drawableMutate);
            }
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            widgetUtil.updateContainerBackground(container, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_TAB_BG_COLOR, INLINE_VIEW_TAB_PILL_BG_FALLBACK_RES, viewTab.getBgColor(), customAction), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_TAB_BORDER_COLOR, R.color.transparent_bg, viewTab.getBorderColor(), customAction), (Integer) 1);
            Intrinsics.checkNotNull(context);
            container.setForeground(widgetUtil.setCustomForeground(context, null, customAction));
            if (TextUtils.isEmpty(viewTab.getBgColor()) && TextUtils.isEmpty(viewTab.getBorderColor())) {
                z10 = false;
            }
            ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (z10) {
                int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
                container.setPaddingRelative(iOsx7Pl0E, 0, iOsx7Pl0E, 0);
                layoutParams.height = ViewUtils.convertDpToPixel(24.0f, context);
            } else {
                container.setPaddingRelative(0, 0, 0, 0);
                layoutParams.height = -2;
            }
            container.setLayoutParams(layoutParams);
        }
    }

    @JvmStatic
    public static final void bindInlineViewTabStyle(TextView viewAll, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction, String storefrontUiType) {
        Intrinsics.checkNotNullParameter(viewAll, "viewAll");
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            bindInlineViewTabTextStyle(viewAll, view, customAction, storefrontUiType);
            bindInlineViewTabContainerStyle(viewAll, view, customAction, storefrontUiType);
        }
    }

    @JvmStatic
    public static final void bindInlineViewTabTextStyle(TextView textView, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction, String storefrontUiType) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (StringsKt.equals("v1", storefrontUiType, true)) {
            setInlineViewTabTextStyle(textView, customAction, inlineViewTabTextColourForV1Revamp(view, customAction, storefrontUiType));
        }
    }

    @JvmStatic
    public static final void centerCtaOnTitle(TextView title, TextView viewAll, int endInsetPx) {
        Intrinsics.checkNotNullParameter(viewAll, "viewAll");
        ViewGroup.LayoutParams layoutParams = viewAll.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.setMarginEnd(endInsetPx);
            viewAll.setLayoutParams(marginLayoutParams);
            viewAll.setGravity(8388629);
            return;
        }
        if (title != null && title.getId() != -1) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.rjljd6i = title.getId();
            layoutParams2.q1ORKN = title.getId();
            layoutParams2.zPJpxWz = -1;
            layoutParams2.qLLw0g = -1;
            layoutParams2.egsKh = 0.5f;
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = 0;
        layoutParams3.setMarginEnd(endInsetPx);
        viewAll.setLayoutParams(layoutParams);
        viewAll.setGravity(8388629);
    }

    @JvmStatic
    public static final void clearBannerNxnCell(View root, ImageView imageView, String viewType) {
        Intrinsics.checkNotNullParameter(root, "root");
        BannerNxnLayoutSpec bannerNxnLayoutSpec = bannerNxnLayoutSpec(viewType);
        if (bannerNxnLayoutSpec == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (bannerNxnLayoutSpec.getZeroItemMargins()) {
                int dimensionPixelSize = root.getResources().getDimensionPixelSize(R.dimen.dimen_8dp);
                int dimensionPixelSize2 = root.getResources().getDimensionPixelSize(R.dimen.dimen_15dp);
                marginLayoutParams.width = -1;
                marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize2);
                marginLayoutParams.setMarginStart(dimensionPixelSize);
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
            } else {
                marginLayoutParams.width = -2;
            }
            root.setLayoutParams(marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
        layoutParams3.ceTXybVl = "H,1:1";
        layoutParams3.fIz14cTt = 1;
        imageView.setLayoutParams(layoutParams3);
        clipBannerNxnImageCorners(imageView, 0);
    }

    @JvmStatic
    public static final void clearBannerNxnItemGap(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        while (true) {
            itemDecorationCount--;
            if (-1 >= itemDecorationCount) {
                return;
            }
            if (recyclerView.getItemDecorationAt(itemDecorationCount) instanceof ItemMarginDecoration) {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    @JvmStatic
    public static final void clearBannerNxnRoot(View root, TextView title, TextView viewAll, RecyclerView recyclerView, String viewType) {
        Intrinsics.checkNotNullParameter(root, "root");
        BannerNxnLayoutSpec bannerNxnLayoutSpec = bannerNxnLayoutSpec(viewType);
        if (bannerNxnLayoutSpec == null) {
            return;
        }
        HomeRevampV3 homeRevampV3 = INSTANCE;
        homeRevampV3.clearV3RootOuterMargins(root);
        if (bannerNxnLayoutSpec.getHasTitle()) {
            if (title != null) {
                title.setMaxLines(2);
                title.setEllipsize(TextUtils.TruncateAt.END);
                ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(0);
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                    title.setLayoutParams(marginLayoutParams);
                }
            }
            if (viewAll != null) {
                homeRevampV3.resetCtaToXml(viewAll);
            }
            if (recyclerView != null) {
                int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R.dimen.dimen_16dp);
                ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart(dimensionPixelSize);
                    marginLayoutParams2.setMarginEnd(dimensionPixelSize);
                    marginLayoutParams2.topMargin = 0;
                    recyclerView.setLayoutParams(marginLayoutParams2);
                }
                recyclerView.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
                recyclerView.setClipToPadding(true);
            }
        }
    }

    @JvmStatic
    public static final void clearDifferentSpacingItemDecoration(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        while (true) {
            itemDecorationCount--;
            if (-1 >= itemDecorationCount) {
                return;
            }
            if (recyclerView.getItemDecorationAt(itemDecorationCount) instanceof ItemMarginDecorationWithDifferentSpacing) {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    private final void clearInlineViewTabContainerStyle(View container) {
        container.setBackground(null);
        container.setForeground(null);
        container.setPaddingRelative(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
            container.setLayoutParams(layoutParams);
        }
    }

    @JvmStatic
    public static final void clearPortrait3xnRoot(View root, ViewGroup headerRow, TextView title, TextView viewAll, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(root, "root");
        INSTANCE.clearV3RootOuterMargins(root);
        ViewGroup.LayoutParams layoutParams = headerRow != null ? headerRow.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            headerRow.setLayoutParams(marginLayoutParams);
        }
        if (headerRow instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) headerRow;
            linearLayout.setGravity(16);
            linearLayout.setClipChildren(true);
            linearLayout.setPaddingRelative(0, 0, 0, 0);
        }
        if (title != null) {
            title.setMaxLines(2);
            title.setEllipsize(TextUtils.TruncateAt.END);
            ViewGroup.LayoutParams layoutParams2 = title.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(0);
                marginLayoutParams2.setMarginEnd(0);
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                title.setLayoutParams(marginLayoutParams2);
            }
        }
        if (viewAll != null) {
            ViewGroup.LayoutParams layoutParams3 = viewAll.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMarginStart(0);
                marginLayoutParams3.topMargin = 0;
                marginLayoutParams3.bottomMargin = 0;
                marginLayoutParams3.setMarginEnd(0);
                marginLayoutParams3.height = viewAll.getResources().getDimensionPixelSize(R.dimen.dimen_24dp);
                viewAll.setLayoutParams(marginLayoutParams3);
            }
            viewAll.setMinHeight(0);
            viewAll.setGravity(8388629);
        }
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams4 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.setMarginStart(0);
                marginLayoutParams4.setMarginEnd(0);
                marginLayoutParams4.topMargin = 0;
                marginLayoutParams4.bottomMargin = 0;
                recyclerView.setLayoutParams(marginLayoutParams4);
            }
            recyclerView.setPadding(0, 0, 0, 0);
            recyclerView.setClipToPadding(false);
            clearBannerNxnItemGap(recyclerView);
        }
    }

    private final void clearV3RootOuterMargins(View root) {
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginStart(0);
        marginLayoutParams.setMarginEnd(0);
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        root.setLayoutParams(marginLayoutParams);
    }

    @JvmStatic
    public static final void clipBannerNxnImageCorners(ImageView imageView, int cornerRadiusDp) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        clipToUniformCornerRadius(imageView, cornerRadiusDp);
    }

    @JvmStatic
    public static final void clipImageCorners(ImageView imageView, int cornerRadiusDp) {
        clipViewCorners(imageView, cornerRadiusDp);
    }

    @JvmStatic
    public static final void clipImageCornersPostLayout(final ImageView imageView, final int cornerRadiusDp) {
        if (imageView == null) {
            return;
        }
        imageView.post(new Runnable() { // from class: net.one97.storefront.utils.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                HomeRevampV3.clipImageCorners(imageView, cornerRadiusDp);
            }
        });
    }

    @JvmStatic
    public static final void clipToUniformCornerRadius(View view, int cornerRadiusDp) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (cornerRadiusDp <= 0) {
            view.setClipToOutline(false);
            view.setOutlineProvider(null);
        } else {
            final float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(cornerRadiusDp);
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.utils.HomeRevampV3.clipToUniformCornerRadius.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View v10, Outline outline) {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, v10.getWidth(), v10.getHeight(), fOsx7Pl0E);
                }
            });
            view.setClipToOutline(true);
        }
    }

    @JvmStatic
    public static final void clipViewCorners(View view, int cornerRadiusDp) {
        if (view == null) {
            return;
        }
        if (cornerRadiusDp <= 0) {
            view.setClipToOutline(false);
            view.setOutlineProvider(null);
        } else {
            final float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(cornerRadiusDp);
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.utils.HomeRevampV3.clipViewCorners.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View v10, Outline outline) {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, v10.getWidth(), v10.getHeight(), fOsx7Pl0E);
                }
            });
            view.setClipToOutline(true);
        }
    }

    @JvmStatic
    public static final void ensureBannerNxnItemGap(RecyclerView recyclerView, int spanCount, int gapPx) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i10 = 0; i10 < itemDecorationCount; i10++) {
            RecyclerView.U080F itemDecorationAt = recyclerView.getItemDecorationAt(i10);
            Intrinsics.checkNotNullExpressionValue(itemDecorationAt, "getItemDecorationAt(...)");
            if (itemDecorationAt instanceof ItemMarginDecoration) {
                ItemMarginDecoration itemMarginDecoration = (ItemMarginDecoration) itemDecorationAt;
                if (itemMarginDecoration.getSpanCount() != spanCount || itemMarginDecoration.getSpacing() != gapPx) {
                    recyclerView.removeItemDecorationAt(i10);
                    break;
                }
                return;
            }
        }
        recyclerView.addItemDecoration(new ItemMarginDecoration(spanCount, gapPx));
    }

    @JvmStatic
    public static final void ensureSmartCard4xnItemDecoration(RecyclerView recyclerView, int spanCount) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R.dimen.dimen_4dp);
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        while (true) {
            itemDecorationCount--;
            if (-1 >= itemDecorationCount) {
                GridI4xnDecoration gridI4xnDecoration = new GridI4xnDecoration(dimensionPixelSize, 0);
                gridI4xnDecoration.setSpanCount(spanCount);
                recyclerView.addItemDecoration(gridI4xnDecoration);
                return;
            } else if (recyclerView.getItemDecorationAt(itemDecorationCount) instanceof GridI4xnDecoration) {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    @JvmStatic
    public static final int getBannerCornerRadius(SFBaseViewHolder holder, Item item) {
        if (!INSTANCE.isV2(holder != null ? holder.getmCustomAction() : null)) {
            return getWIDGET_CORNER_RADIUS();
        }
        if (item != null) {
            return item.getBannerCornerRadius();
        }
        return 0;
    }

    public static final int getWIDGET_CORNER_RADIUS() {
        return ((Number) WIDGET_CORNER_RADIUS.getValue()).intValue();
    }

    @JvmStatic
    public static final float getWidgetCornerRadius(CustomAction customAction, float defaultValue) {
        return INSTANCE.isV2(customAction) ? defaultValue : getWIDGET_CORNER_RADIUS();
    }

    @JvmStatic
    public static final GridI4xnDecoration gridItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GridI4xnDecoration((int) context.getResources().getDimension(R.dimen.dimen_4dp), (int) context.getResources().getDimension(R.dimen.dimen_16));
    }

    @JvmStatic
    public static final boolean hasRenderable4xnTitle(String title) {
        return !TextUtils.isEmpty(title);
    }

    @JvmStatic
    public static final void hideLegacySmartIconListHeaders(View legacyHeader, View viewName, View subtitle) {
        if (legacyHeader != null) {
            legacyHeader.setVisibility(8);
        }
        if (viewName != null) {
            viewName.setVisibility(8);
        }
        if (subtitle != null) {
            subtitle.setVisibility(8);
        }
    }

    private final void hideUnusedHorizontalCarouselChrome(View root) {
        int[] iArr = {R.id.custom_seekbar_stub, R.id.footer_view_stub_rv, R.id.footer_view_stub_compose, R.id.footer2_view_stub, R.id.footer_tv, R.id.header_view_stub};
        for (int i10 = 0; i10 < 6; i10++) {
            View viewFindViewById = root.findViewById(iArr[i10]);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    marginLayoutParams.height = 0;
                    viewFindViewById.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    @JvmStatic
    public static final String inlineViewTabTextColourForV1Revamp(net.one97.storefront.modal.sfcommon.View view, CustomAction customAction, String storefrontUiType) {
        ViewTab viewTab;
        String textColour;
        if (customAction == null || !isHomeRevampV3(customAction) || !StringsKt.equals("v1", storefrontUiType, true) || view == null || (viewTab = view.getViewTab()) == null || (textColour = viewTab.getTextColour()) == null || StringsKt.isBlank(textColour)) {
            return null;
        }
        return textColour;
    }

    @JvmStatic
    public static final boolean input4xnTagEnabled(String type, TextView llGroupGrid) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(llGroupGrid, "llGroupGrid");
        boolean zEquals = StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN, type, false);
        boolean zEquals2 = StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, type, false);
        if (zEquals) {
            ViewGroup.LayoutParams layoutParams = llGroupGrid.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, 0, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                llGroupGrid.setLayoutParams(marginLayoutParams);
            }
        }
        if (zEquals2) {
            ViewGroup.LayoutParams layoutParams2 = llGroupGrid.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, 0, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                llGroupGrid.setLayoutParams(marginLayoutParams2);
            }
            llGroupGrid.setHeight(p497q7.LNd998w.osx7Pl0E(16));
            if (Build.VERSION.SDK_INT >= 28) {
                llGroupGrid.setLineHeight(p497q7.LNd998w.osx7Pl0E(12));
            }
            llGroupGrid.setTextSize(1, 8.0f);
        }
        return zEquals || zEquals2;
    }

    @JvmStatic
    public static final boolean isCarousel1V1New(String viewType, String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals("carousel-1", viewType, true) && StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean isCarousel2V1New(String viewType, String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals("carousel-2", viewType, true) && StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean isComboCarouselV1New(String viewType, String storefrontUiType) {
        return StringsKt.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL, viewType, true) && StringsKt.equals("v1", storefrontUiType, true);
    }

    @JvmStatic
    public static final boolean isHomeRevampV3(CustomAction customAction) {
        return true;
    }

    @JvmStatic
    public static final boolean isLandscapeCardCarouselV1New(String viewType, String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, viewType, true) && StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean isSmartCard4xnV1New(String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean isSmartIconButtonV1New(String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean isSmartIconListV1New(String viewType, String storefrontUiType, CustomAction customAction) {
        return StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_LIST, viewType, true) && StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    private final boolean isV2(CustomAction customAction) {
        return StringsKt.equals("v2", SFUtils.getStorefrontUIType(customAction), true);
    }

    private final void resetCtaToXml(TextView viewAll) {
        ViewGroup.LayoutParams layoutParams = viewAll.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.rjljd6i = 0;
        layoutParams2.q1ORKN = -1;
        layoutParams2.zPJpxWz = -1;
        layoutParams2.qLLw0g = -1;
        layoutParams2.egsKh = 0.5f;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = viewAll.getResources().getDimensionPixelSize(R.dimen.wTopBottomPadding);
        layoutParams2.setMarginEnd(viewAll.getResources().getDimensionPixelSize(R.dimen.dimen_16dp));
        viewAll.setLayoutParams(layoutParams2);
        viewAll.setGravity(8388613);
    }

    @JvmStatic
    public static final void setInlineViewTabTextStyle(TextView textView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        setInlineViewTabTextStyle$default(textView, customAction, null, 4, null);
    }

    public static /* synthetic */ void setInlineViewTabTextStyle$default(TextView textView, CustomAction customAction, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        setInlineViewTabTextStyle(textView, customAction, str);
    }

    @JvmStatic
    public static final boolean shouldApplyBannerNxnV1New(String storefrontUiType, CustomAction customAction, String viewType) {
        return bannerNxnLayoutSpec(viewType) != null && StringsKt.equals("v1", storefrontUiType, true) && customAction != null && isHomeRevampV3(customAction);
    }

    @JvmStatic
    public static final boolean shouldShowHorizontalCarouselViewTab(net.one97.storefront.modal.sfcommon.View sfView) {
        if (sfView == null || TextUtils.isEmpty(sfView.getTitle())) {
            return false;
        }
        return sfView.isValidVewAllData() || sfView.isShowOnlyViewAllData();
    }

    @JvmStatic
    public static final boolean shouldShowInlineViewTabV3(net.one97.storefront.modal.sfcommon.View view) {
        if (view == null || TextUtils.isEmpty(view.getTitle())) {
            return false;
        }
        return view.isValidVewAllData();
    }

    @JvmStatic
    public static final GridI4xnDecoration smartCard4xnItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GridI4xnDecoration((int) context.getResources().getDimension(R.dimen.dimen_4dp));
    }

    @JvmStatic
    public static final int smartIcon4xnExpandGoneTopMarginPx(boolean hasTitle, boolean isSmartCard4xnV1New) {
        if (hasTitle || isSmartCard4xnV1New) {
            return 0;
        }
        return p497q7.LNd998w.osx7Pl0E(16);
    }

    @JvmStatic
    public static final int smartIcon4xnGridRvTopMarginPx(boolean hasTitle, boolean isInput4xn) {
        if (!hasTitle) {
            return 0;
        }
        HomeRevampV3 homeRevampV3 = INSTANCE;
        return isInput4xn ? homeRevampV3.getSPACE_GRID_TITLE_TOP_INPUT_4XN() : homeRevampV3.TITLE_GRID_SPACING();
    }

    @JvmStatic
    public static final int smartIconButtonIconSizeDp(Item item) {
        HashMap<Object, Object> stateMap;
        Object obj = (item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(SFConstants.SPAN_SIZE);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        return (num == null || num.intValue() == -1 || num.intValue() != 3) ? 36 : 28;
    }

    @JvmStatic
    public static final void updateHeaderV1ForRevampV3(TextView textView, ImageView imageView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        if (textView != null) {
            INSTANCE.setTitleStyle(textView, customAction);
        }
        if (imageView != null) {
            INSTANCE.updateImageViewConstraints(imageView);
        }
    }

    public final int TITLE_GRID_SPACING() {
        return p497q7.LNd998w.osx7Pl0E(12);
    }

    public final int getGRID_CONTENT_H_MARGIN() {
        return ((Number) GRID_CONTENT_H_MARGIN.getValue()).intValue();
    }

    public final int getGridTopSpacing(int widgetType) {
        return getSPACE_TITLE_TOP();
    }

    public final Set<String> getHomeRevampBorderWidgets() {
        return HomeRevampBorderWidgets;
    }

    public final int getLEFT_RIGHT_MARGIN_V3() {
        return ((Number) LEFT_RIGHT_MARGIN_V3.getValue()).intValue();
    }

    public final int getSPACE_GRID_TITLE_TOP() {
        return ((Number) SPACE_GRID_TITLE_TOP.getValue()).intValue();
    }

    public final int getSPACE_GRID_TITLE_TOP_INPUT_4XN() {
        return ((Number) SPACE_GRID_TITLE_TOP_INPUT_4XN.getValue()).intValue();
    }

    public final int getSPACE_TITLE_BOTTOM() {
        return ((Number) SPACE_TITLE_BOTTOM.getValue()).intValue();
    }

    public final int getSPACE_TITLE_START() {
        return ((Number) SPACE_TITLE_START.getValue()).intValue();
    }

    public final int getSPACE_TITLE_TOP() {
        return ((Number) SPACE_TITLE_TOP.getValue()).intValue();
    }

    public final int getSPACE_WIDGET_PADDING_BOTTOM() {
        return ((Number) SPACE_WIDGET_PADDING_BOTTOM.getValue()).intValue();
    }

    public final int getTOP_BOTTOM_MARGIN_V3() {
        return ((Number) TOP_BOTTOM_MARGIN_V3.getValue()).intValue();
    }

    public final void setForeGround(ViewGroup rootView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        rootView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(getWIDGET_CORNER_RADIUS()), customAction));
    }

    public final void setForeGroundForView(View rootView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        rootView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(getWIDGET_CORNER_RADIUS()), customAction));
    }

    public final void setHeaderCtaStyle(TextView ctaTextView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(ctaTextView, "ctaTextView");
        ctaTextView.setTextSize(1, 12.0f);
        ExtensionUtils.INSTANCE.setCustomFont(ctaTextView, ctaTextView.getContext(), SFConstants.INTER_MEDIUM);
        SFPaletteUtility.setSfTextColor(ctaTextView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.HEADER_CTA_TEXT_COLOR, R.color.cta_color_regular, null, customAction));
        ctaTextView.setLetterSpacing(0.0f);
    }

    public final void setInnerRVSpacings(View view, boolean isFixed) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(isFixed ? 8 : 0);
            marginLayoutParams.setMargins(iOsx7Pl0E, p497q7.LNd998w.osx7Pl0E(8), iOsx7Pl0E, 0);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public final void setItemTextStyle(TextView itemTextView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(itemTextView, "itemTextView");
        itemTextView.setTextSize(1, 12.0f);
        SFPaletteUtility.setSfTextColor(itemTextView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.color_414244, null, customAction));
        itemTextView.setEllipsize(TextUtils.TruncateAt.END);
        ExtensionUtils.INSTANCE.setCustomFont(itemTextView, itemTextView.getContext(), SFConstants.INTER_MEDIUM);
    }

    public final void setItemTextStyleCustom1(TextView itemTextView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(itemTextView, "itemTextView");
        itemTextView.setTextSize(1, 14.0f);
        SFPaletteUtility.setSfTextColor(itemTextView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, customAction));
        itemTextView.setEllipsize(TextUtils.TruncateAt.END);
        ExtensionUtils.INSTANCE.setCustomFont(itemTextView, itemTextView.getContext(), SFConstants.INTER_REGULAR);
    }

    public final void setTitleStyle(TextView titleTextView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(titleTextView, "titleTextView");
        titleTextView.setTextSize(1, 20.0f);
        ExtensionUtils.INSTANCE.setCustomFont(titleTextView, titleTextView.getContext(), SFConstants.INTER_BOLD);
        SFPaletteUtility.setSfTextColor(titleTextView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, null, customAction));
        titleTextView.setLetterSpacing(0.0f);
    }

    public final void updateImageViewConstraints(ImageView imageView) {
        ViewGroup.LayoutParams layoutParams;
        if (imageView == null || (layoutParams = imageView.getLayoutParams()) == null) {
            return;
        }
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(24);
        layoutParams.width = iOsx7Pl0E;
        layoutParams.height = iOsx7Pl0E;
        imageView.setLayoutParams(layoutParams);
    }

    @JvmStatic
    public static final void applyCarousel1Cell(View itemView, ImageView imageView, CustomAction customAction, String parentType, String storefrontUiType, boolean isLastItem, Item item) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (isCarousel1V1New(parentType, storefrontUiType, customAction)) {
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(isLastItem ? 0 : p497q7.LNd998w.osx7Pl0E(12));
                itemView.setLayoutParams(marginLayoutParams);
            }
            INSTANCE.applyCarousel1ImagePlaceholder(imageView, item, customAction);
            clipImageCornersPostLayout(imageView, 24);
        }
    }

    @JvmStatic
    public static final void applyCarousel2Cell(View itemView, ImageView imageView, CustomAction customAction, String str, String str2, boolean z10, Item item) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applyCarousel2Cell$default(itemView, imageView, customAction, str, str2, z10, item, null, 128, null);
    }

    @JvmStatic
    public static final void applyLandscapeCardCarouselCell(View itemView, ImageView imageView, CustomAction customAction, String parentType, String storefrontUiType, boolean isLastItem, Item item) {
        Item.LayoutData layout;
        Item.LayoutData layout2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        String titleTextColor = null;
        if (imageView != null) {
            if (TextUtils.isEmpty(item != null ? item.getmImageUrl() : null)) {
                imageView.setImageDrawable(null);
            }
        }
        if (isLandscapeCardCarouselV1New(parentType, storefrontUiType, customAction)) {
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(isLastItem ? 0 : p497q7.LNd998w.osx7Pl0E(8));
                itemView.setLayoutParams(marginLayoutParams);
            }
            INSTANCE.applyLandscapeCardItemBackground(itemView, item, customAction);
            applyThemedItemRipple(itemView, 24, customAction);
            clipImageCornersPostLayout(imageView, 24);
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(16);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(12);
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart(iOsx7Pl0E);
                    imageView.setLayoutParams(marginLayoutParams2);
                }
            }
            TextView textView = (TextView) itemView.findViewById(R.id.tv_title);
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.setMarginStart(iOsx7Pl0E2);
                    textView.setLayoutParams(marginLayoutParams3);
                }
                textView.setTextSize(1, 16.0f);
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
                SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, (item == null || (layout2 = item.getLayout()) == null) ? null : layout2.getNameTextColor(), customAction));
            }
            TextView textView2 = (TextView) itemView.findViewById(R.id.tv_sub_title);
            if (textView2 != null) {
                ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.setMarginStart(iOsx7Pl0E2);
                    textView2.setLayoutParams(marginLayoutParams4);
                }
                textView2.setTextSize(1, 14.0f);
                ExtensionUtils.INSTANCE.setCustomFont(textView2, textView2.getContext(), SFConstants.INTER_REGULAR);
                SFPalette.TEXT text = SFPalette.TEXT.ITEM_MODERATE_SUBTITLE_COLOR;
                int i10 = R.color.color_414244;
                if (item != null && (layout = item.getLayout()) != null) {
                    titleTextColor = layout.getTitleTextColor();
                }
                SFPaletteUtility.setSfTextColor(textView2, SFPaletteUtility.createSfTextColor(text, i10, titleTextColor, customAction));
            }
        }
    }

    @JvmStatic
    public static final void applySmartIconListCell(View itemView, ImageView imageView, CustomAction customAction, boolean z10) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        applySmartIconListCell$default(itemView, imageView, customAction, z10, false, 16, null);
    }

    @JvmStatic
    public static final void setInlineViewTabTextStyle(TextView textView, CustomAction customAction, String textColourHex) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextSize(1, 14.0f);
        ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TAB_COLOR, VIEW_TAB_TEXT_FALLBACK_COLOR_RES, textColourHex, customAction));
        textView.setLetterSpacing(0.0f);
    }

    @JvmStatic
    public static final void applyCarousel2Cell(View itemView, ImageView imageView, CustomAction customAction, String parentType, String storefrontUiType, boolean isLastItem, Item item, View separatorView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (isCarousel2V1New(parentType, storefrontUiType, customAction)) {
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(isLastItem ? 0 : p497q7.LNd998w.osx7Pl0E(12));
                itemView.setLayoutParams(marginLayoutParams);
            }
            if (imageView != null) {
                imageView.setPadding(0, 0, 0, 0);
            }
            if (separatorView != null) {
                if (isLastItem) {
                    separatorView.setVisibility(8);
                } else {
                    separatorView.setVisibility(0);
                    Context context = separatorView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    separatorView.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.tabbed_divider, null, customAction), false, 4, null));
                }
            }
            INSTANCE.applyCarousel1ImagePlaceholder(imageView, item, customAction);
            clipImageCornersPostLayout(imageView, 24);
        }
    }

    @JvmStatic
    public static final void applySmartIconListCell(View itemView, ImageView iconView, CustomAction customAction, boolean isLastItem, boolean isLastRow) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = isLastRow ? 0 : p497q7.LNd998w.osx7Pl0E(8);
            marginLayoutParams.setMarginEnd(isLastItem ? 0 : p497q7.LNd998w.osx7Pl0E(8));
            itemView.setLayoutParams(marginLayoutParams);
        }
        itemView.setForeground(null);
        for (View view : CollectionsKt.listOfNotNull((Object[]) new View[]{iconView, itemView.findViewById(R.id.textView)})) {
            applyThemedItemRipple(view, 0, customAction);
            view.setDuplicateParentStateEnabled(true);
        }
    }

    @Deprecated(message = "Use TITLE_GRID_SPACING() / V1_NEW_TITLE_TO_CONTENT_GAP_DP")
    public static /* synthetic */ void getSPACE_GRID_TITLE_TOP$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getWIDGET_CORNER_RADIUS$annotations() {
    }
}
