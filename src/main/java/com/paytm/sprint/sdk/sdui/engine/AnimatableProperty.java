package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "", "<init>", "(Ljava/lang/String;I)V", "Alpha", "Scale", "ScaleX", "ScaleY", "Rotate", "OffsetX", "OffsetY", "BackgroundColor", "BorderColor", "BorderWidth", "CornerRadius", "ShadowElevation", "Blur", "Padding", p497q7.SFMiYa.FILTER_BY_COLOR, "FontSize", "FontWeight", "LetterSpacing", "LineHeight", "Content", "Width", "Height", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AnimatableProperty {
    Alpha,
    Scale,
    ScaleX,
    ScaleY,
    Rotate,
    OffsetX,
    OffsetY,
    BackgroundColor,
    BorderColor,
    BorderWidth,
    CornerRadius,
    ShadowElevation,
    Blur,
    Padding,
    Color,
    FontSize,
    FontWeight,
    LetterSpacing,
    LineHeight,
    Content,
    Width,
    Height;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty$Companion;", "", "<init>", "()V", "fromJson", "Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "raw", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final AnimatableProperty fromJson(String raw) {
            if (raw == null) {
                return null;
            }
            switch (raw.hashCode()) {
                case -1548407259:
                    if (raw.equals("offsetX")) {
                        return AnimatableProperty.OffsetX;
                    }
                    return null;
                case -1548407258:
                    if (raw.equals("offsetY")) {
                        return AnimatableProperty.OffsetY;
                    }
                    return null;
                case -1221029593:
                    if (raw.equals("height")) {
                        return AnimatableProperty.Height;
                    }
                    return null;
                case -925180581:
                    if (raw.equals("rotate")) {
                        return AnimatableProperty.Rotate;
                    }
                    return null;
                case -908189618:
                    if (raw.equals("scaleX")) {
                        return AnimatableProperty.ScaleX;
                    }
                    return null;
                case -908189617:
                    if (raw.equals("scaleY")) {
                        return AnimatableProperty.ScaleY;
                    }
                    return null;
                case -806339567:
                    if (raw.equals("padding")) {
                        return AnimatableProperty.Padding;
                    }
                    return null;
                case -734428249:
                    if (raw.equals("fontWeight")) {
                        return AnimatableProperty.FontWeight;
                    }
                    return null;
                case -515807685:
                    if (raw.equals("lineHeight")) {
                        return AnimatableProperty.LineHeight;
                    }
                    return null;
                case 3027047:
                    if (raw.equals("blur")) {
                        return AnimatableProperty.Blur;
                    }
                    return null;
                case 92909918:
                    if (raw.equals("alpha")) {
                        return AnimatableProperty.Alpha;
                    }
                    return null;
                case 94842723:
                    if (raw.equals("color")) {
                        return AnimatableProperty.Color;
                    }
                    return null;
                case 109250890:
                    if (raw.equals("scale")) {
                        return AnimatableProperty.Scale;
                    }
                    return null;
                case 113126854:
                    if (raw.equals(p497q7.SFMiYa.WIDTH)) {
                        return AnimatableProperty.Width;
                    }
                    return null;
                case 355539229:
                    if (raw.equals("shadowElevation")) {
                        return AnimatableProperty.ShadowElevation;
                    }
                    return null;
                case 365601008:
                    if (raw.equals("fontSize")) {
                        return AnimatableProperty.FontSize;
                    }
                    return null;
                case 583595847:
                    if (raw.equals("cornerRadius")) {
                        return AnimatableProperty.CornerRadius;
                    }
                    return null;
                case 722830999:
                    if (raw.equals("borderColor")) {
                        return AnimatableProperty.BorderColor;
                    }
                    return null;
                case 741115130:
                    if (raw.equals("borderWidth")) {
                        return AnimatableProperty.BorderWidth;
                    }
                    return null;
                case 951530617:
                    if (raw.equals("content")) {
                        return AnimatableProperty.Content;
                    }
                    return null;
                case 1287124693:
                    if (raw.equals("backgroundColor")) {
                        return AnimatableProperty.BackgroundColor;
                    }
                    return null;
                case 2111078717:
                    if (raw.equals("letterSpacing")) {
                        return AnimatableProperty.LetterSpacing;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    public static EnumEntries<AnimatableProperty> getEntries() {
        return $ENTRIES;
    }
}
