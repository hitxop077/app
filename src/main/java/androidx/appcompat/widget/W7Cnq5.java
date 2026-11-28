package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public static final PorterDuff.Mode aXYSYCVY = PorterDuff.Mode.SRC_IN;
    public static W7Cnq5 eLbhX59K;
    public ZKBAd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ZKBAd.RFQ3AA8 {
        public final int[] eszJ2B0a = {phbrmr.N1vNRFSd.abc_textfield_search_default_mtrl_alpha, phbrmr.N1vNRFSd.abc_textfield_default_mtrl_alpha, phbrmr.N1vNRFSd.abc_ab_share_pack_mtrl_alpha};
        public final int[] aXYSYCVY = {phbrmr.N1vNRFSd.abc_ic_commit_search_api_mtrl_alpha, phbrmr.N1vNRFSd.abc_seekbar_tick_mark_material, phbrmr.N1vNRFSd.abc_ic_menu_share_mtrl_alpha, phbrmr.N1vNRFSd.abc_ic_menu_copy_mtrl_am_alpha, phbrmr.N1vNRFSd.abc_ic_menu_cut_mtrl_alpha, phbrmr.N1vNRFSd.abc_ic_menu_selectall_mtrl_alpha, phbrmr.N1vNRFSd.abc_ic_menu_paste_mtrl_am_alpha};
        public final int[] eLbhX59K = {phbrmr.N1vNRFSd.abc_textfield_activated_mtrl_alpha, phbrmr.N1vNRFSd.abc_textfield_search_activated_mtrl_alpha, phbrmr.N1vNRFSd.abc_cab_background_top_mtrl_alpha, phbrmr.N1vNRFSd.abc_text_cursor_material, phbrmr.N1vNRFSd.abc_text_select_handle_left_mtrl, phbrmr.N1vNRFSd.abc_text_select_handle_middle_mtrl, phbrmr.N1vNRFSd.abc_text_select_handle_right_mtrl};
        public final int[] zDWsfFRp = {phbrmr.N1vNRFSd.abc_popup_background_mtrl_mult, phbrmr.N1vNRFSd.abc_cab_background_internal_bg, phbrmr.N1vNRFSd.abc_menu_hardkey_panel_mtrl_mult};
        public final int[] ivfTYNl = {phbrmr.N1vNRFSd.abc_tab_indicator_material, phbrmr.N1vNRFSd.abc_textfield_search_material};
        public final int[] osx7Pl0E = {phbrmr.N1vNRFSd.abc_btn_check_material, phbrmr.N1vNRFSd.abc_btn_radio_material, phbrmr.N1vNRFSd.abc_btn_check_material_anim, phbrmr.N1vNRFSd.abc_btn_radio_material_anim};

        @Override // androidx.appcompat.widget.ZKBAd.RFQ3AA8
        public ColorStateList aXYSYCVY(Context context, int i10) {
            if (i10 == phbrmr.N1vNRFSd.abc_edit_text_material) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_edittext);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_switch_track_mtrl_alpha) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_switch_track);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_switch_thumb_material) {
                return qLLw0g(context);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_btn_default_mtrl_shape) {
                return zPJpxWz(context);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_btn_borderless_material) {
                return dUI84(context);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_btn_colored_material) {
                return rjljd6i(context);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_spinner_mtrl_am_alpha || i10 == phbrmr.N1vNRFSd.abc_spinner_textfield_background_material) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_spinner);
            }
            if (osx7Pl0E(this.aXYSYCVY, i10)) {
                return RNKsLmd.ivfTYNl(context, phbrmr.MY3jR.colorControlNormal);
            }
            if (osx7Pl0E(this.ivfTYNl, i10)) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_default);
            }
            if (osx7Pl0E(this.osx7Pl0E, i10)) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_btn_checkable);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_seekbar_thumb_material) {
                return epklhjf.MY3jR.eszJ2B0a(context, phbrmr.RFQ3AA8.abc_tint_seek_thumb);
            }
            return null;
        }

        public final ColorStateList dUI84(Context context) {
            return oZ7qYn(context, 0);
        }

        @Override // androidx.appcompat.widget.ZKBAd.RFQ3AA8
        public PorterDuff.Mode eLbhX59K(int i10) {
            if (i10 == phbrmr.N1vNRFSd.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ZKBAd.RFQ3AA8
        public Drawable eszJ2B0a(ZKBAd zKBAd, Context context, int i10) {
            if (i10 == phbrmr.N1vNRFSd.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{zKBAd.rjljd6i(context, phbrmr.N1vNRFSd.abc_cab_background_internal_bg), zKBAd.rjljd6i(context, phbrmr.N1vNRFSd.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == phbrmr.N1vNRFSd.abc_ratingbar_material) {
                return q1ORKN(zKBAd, context, phbrmr.LNd998w.abc_star_big);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_ratingbar_indicator_material) {
                return q1ORKN(zKBAd, context, phbrmr.LNd998w.abc_star_medium);
            }
            if (i10 == phbrmr.N1vNRFSd.abc_ratingbar_small_material) {
                return q1ORKN(zKBAd, context, phbrmr.LNd998w.abc_star_small);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.ZKBAd.RFQ3AA8
        public boolean ivfTYNl(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = W7Cnq5.aXYSYCVY;
            if (!osx7Pl0E(this.eszJ2B0a, i10)) {
                if (osx7Pl0E(this.eLbhX59K, i10)) {
                    i11 = phbrmr.MY3jR.colorControlActivated;
                } else {
                    if (osx7Pl0E(this.zDWsfFRp, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i10 == phbrmr.N1vNRFSd.abc_list_divider_mtrl_alpha) {
                            iRound = Math.round(40.8f);
                            i11 = 16842800;
                            mode = mode;
                        } else if (i10 != phbrmr.N1vNRFSd.abc_dialog_material_background) {
                            i11 = 0;
                            z10 = false;
                            iRound = -1;
                        }
                        z10 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(W7Cnq5.ivfTYNl(RNKsLmd.eLbhX59K(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = phbrmr.MY3jR.colorControlNormal;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(W7Cnq5.ivfTYNl(RNKsLmd.eLbhX59K(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        public final ColorStateList oZ7qYn(Context context, int i10) {
            int iELbhX59K = RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorControlHighlight);
            return new ColorStateList(new int[][]{RNKsLmd.aXYSYCVY, RNKsLmd.ivfTYNl, RNKsLmd.eLbhX59K, RNKsLmd.rjljd6i}, new int[]{RNKsLmd.aXYSYCVY(context, phbrmr.MY3jR.colorButtonNormal), xg1i86h.LNd998w.qLLw0g(iELbhX59K, i10), xg1i86h.LNd998w.qLLw0g(iELbhX59K, i10), i10});
        }

        public final boolean osx7Pl0E(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public final LayerDrawable q1ORKN(ZKBAd zKBAd, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableRjljd6i = zKBAd.rjljd6i(context, phbrmr.N1vNRFSd.abc_star_black_48dp);
            Drawable drawableRjljd6i2 = zKBAd.rjljd6i(context, phbrmr.N1vNRFSd.abc_star_half_black_48dp);
            if ((drawableRjljd6i instanceof BitmapDrawable) && drawableRjljd6i.getIntrinsicWidth() == dimensionPixelSize && drawableRjljd6i.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableRjljd6i;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableRjljd6i.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableRjljd6i.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableRjljd6i2 instanceof BitmapDrawable) && drawableRjljd6i2.getIntrinsicWidth() == dimensionPixelSize && drawableRjljd6i2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableRjljd6i2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableRjljd6i2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableRjljd6i2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        public final ColorStateList qLLw0g(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i10 = phbrmr.MY3jR.colorSwitchThumbNormal;
            ColorStateList colorStateListIvfTYNl = RNKsLmd.ivfTYNl(context, i10);
            if (colorStateListIvfTYNl == null || !colorStateListIvfTYNl.isStateful()) {
                iArr[0] = RNKsLmd.aXYSYCVY;
                iArr2[0] = RNKsLmd.aXYSYCVY(context, i10);
                iArr[1] = RNKsLmd.osx7Pl0E;
                iArr2[1] = RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorControlActivated);
                iArr[2] = RNKsLmd.rjljd6i;
                iArr2[2] = RNKsLmd.eLbhX59K(context, i10);
            } else {
                int[] iArr3 = RNKsLmd.aXYSYCVY;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListIvfTYNl.getColorForState(iArr3, 0);
                iArr[1] = RNKsLmd.osx7Pl0E;
                iArr2[1] = RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorControlActivated);
                iArr[2] = RNKsLmd.rjljd6i;
                iArr2[2] = colorStateListIvfTYNl.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        public final ColorStateList rjljd6i(Context context) {
            return oZ7qYn(context, RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorAccent));
        }

        public final void uTIfLNK0(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = W7Cnq5.aXYSYCVY;
            }
            drawableMutate.setColorFilter(W7Cnq5.ivfTYNl(i10, mode));
        }

        @Override // androidx.appcompat.widget.ZKBAd.RFQ3AA8
        public boolean zDWsfFRp(Context context, int i10, Drawable drawable) {
            if (i10 == phbrmr.N1vNRFSd.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i11 = phbrmr.MY3jR.colorControlNormal;
                uTIfLNK0(drawableFindDrawableByLayerId, RNKsLmd.eLbhX59K(context, i11), W7Cnq5.aXYSYCVY);
                uTIfLNK0(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), RNKsLmd.eLbhX59K(context, i11), W7Cnq5.aXYSYCVY);
                uTIfLNK0(layerDrawable.findDrawableByLayerId(R.id.progress), RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorControlActivated), W7Cnq5.aXYSYCVY);
                return true;
            }
            if (i10 != phbrmr.N1vNRFSd.abc_ratingbar_material && i10 != phbrmr.N1vNRFSd.abc_ratingbar_indicator_material && i10 != phbrmr.N1vNRFSd.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            uTIfLNK0(layerDrawable2.findDrawableByLayerId(R.id.background), RNKsLmd.aXYSYCVY(context, phbrmr.MY3jR.colorControlNormal), W7Cnq5.aXYSYCVY);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i12 = phbrmr.MY3jR.colorControlActivated;
            uTIfLNK0(drawableFindDrawableByLayerId2, RNKsLmd.eLbhX59K(context, i12), W7Cnq5.aXYSYCVY);
            uTIfLNK0(layerDrawable2.findDrawableByLayerId(R.id.progress), RNKsLmd.eLbhX59K(context, i12), W7Cnq5.aXYSYCVY);
            return true;
        }

        public final ColorStateList zPJpxWz(Context context) {
            return oZ7qYn(context, RNKsLmd.eLbhX59K(context, phbrmr.MY3jR.colorButtonNormal));
        }
    }

    public static synchronized W7Cnq5 aXYSYCVY() {
        try {
            if (eLbhX59K == null) {
                oZ7qYn();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    public static synchronized PorterDuffColorFilter ivfTYNl(int i10, PorterDuff.Mode mode) {
        return ZKBAd.qLLw0g(i10, mode);
    }

    public static synchronized void oZ7qYn() {
        if (eLbhX59K == null) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            eLbhX59K = w7Cnq5;
            w7Cnq5.eszJ2B0a = ZKBAd.dUI84();
            eLbhX59K.eszJ2B0a.oyaOvpOs(new MY3jR());
        }
    }

    public static void rjljd6i(Drawable drawable, UjGBKKw ujGBKKw, int[] iArr) {
        ZKBAd.bsO5Vo(drawable, ujGBKKw, iArr);
    }

    public synchronized void dUI84(Context context) {
        this.eszJ2B0a.jAM6dcNA(context);
    }

    public synchronized Drawable eLbhX59K(Context context, int i10) {
        return this.eszJ2B0a.rjljd6i(context, i10);
    }

    public synchronized ColorStateList osx7Pl0E(Context context, int i10) {
        return this.eszJ2B0a.q1ORKN(context, i10);
    }

    public synchronized Drawable zDWsfFRp(Context context, int i10, boolean z10) {
        return this.eszJ2B0a.zPJpxWz(context, i10, z10);
    }
}
