package Nd;

import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst {
    public boolean aXYSYCVY;
    public String[] bsO5Vo;
    public Item dUI84;
    public View eLbhX59K;
    public boolean eszJ2B0a;
    public Item ivfTYNl;
    public Item oZ7qYn;
    public Item osx7Pl0E;
    public Item q1ORKN;
    public Long qLLw0g;
    public View sMxPLer;
    public Long uYRSwDm;
    public View yxejkub;
    public Item zDWsfFRp;
    public String zPJpxWz;
    public String rjljd6i = "v1";
    public Boolean uTIfLNK0 = Boolean.FALSE;
    public boolean mTWLV = false;
    public String rJCQt16 = SFConstants.UI_TYPE_DARK;
    public int jAM6dcNA = -1;
    public int rtsRj = -1;
    public int oyaOvpOs = -1;
    public String n84TFkA9 = "#FFFFFF";

    public void aNB31q(View view) {
        this.eLbhX59K = view;
    }

    public Item aXYSYCVY() {
        return this.dUI84;
    }

    public void bsO5Vo(Item item) {
        this.dUI84 = item;
    }

    public void c1pvtY(String str) {
        this.rJCQt16 = str;
    }

    public void ceTXybVl(int i10) {
        this.oyaOvpOs = i10;
    }

    public void d3penA(Item item) {
        this.q1ORKN = item;
    }

    public String[] dUI84() {
        return this.bsO5Vo;
    }

    public void eImdmIyv(Item item) {
        this.ivfTYNl = item;
    }

    public String eLbhX59K() {
        return this.rJCQt16;
    }

    public void eTQUrp(String str) {
        this.n84TFkA9 = str;
    }

    public void egsKh(View view) {
        View view2 = this.yxejkub;
        if (view2 == null || view2.getItems() == null || this.yxejkub.getItems().isEmpty()) {
            this.yxejkub = view;
        } else if (this.yxejkub.getItems() != null) {
            this.yxejkub.getItems().addAll(view.mItems);
        }
    }

    public Item eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public void f4bPf(Item item) {
        this.oZ7qYn = item;
    }

    public void fk0tr(Long l10) {
        this.uYRSwDm = l10;
    }

    public void gA0EO(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public int ivfTYNl() {
        return this.jAM6dcNA;
    }

    public boolean jAM6dcNA() {
        return this.aXYSYCVY;
    }

    public void jdF33N(int i10) {
        this.rtsRj = i10;
    }

    public void mK94T(int i10) {
        this.jAM6dcNA = i10;
    }

    public Boolean mTWLV() {
        return this.uTIfLNK0;
    }

    public void myMyVU(Boolean bool) {
        this.uTIfLNK0 = bool;
    }

    public void n84TFkA9(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public void nyeBEo(String[] strArr) {
        this.bsO5Vo = strArr;
    }

    public Item oZ7qYn() {
        return this.zDWsfFRp;
    }

    public String osx7Pl0E() {
        return this.n84TFkA9;
    }

    public void oyaOvpOs(Item item) {
        this.osx7Pl0E = item;
    }

    public View q1ORKN() {
        return this.yxejkub;
    }

    public View qLLw0g() {
        return this.sMxPLer;
    }

    public View rJCQt16() {
        return this.eLbhX59K;
    }

    public int rjljd6i() {
        return this.rtsRj;
    }

    public boolean rtsRj() {
        return this.mTWLV;
    }

    public void sMxPLer(boolean z10) {
        this.mTWLV = z10;
    }

    public void sgXstV(String str) {
        this.zPJpxWz = str;
    }

    public int uTIfLNK0() {
        return this.oyaOvpOs;
    }

    public Item uYRSwDm() {
        return this.q1ORKN;
    }

    public void wtGiK9b(Item item) {
        this.zDWsfFRp = item;
    }

    public void ydGaB1bU(Long l10) {
        this.qLLw0g = l10;
    }

    public Item yxejkub() {
        return this.oZ7qYn;
    }

    public void z3luKc(View view) {
        this.sMxPLer = view;
    }

    public Item zDWsfFRp() {
        return this.ivfTYNl;
    }

    public Long zPJpxWz() {
        Long l10 = this.uYRSwDm;
        return Long.valueOf(l10 != null ? l10.longValue() : -1L);
    }
}
