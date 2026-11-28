package f5kfo1;

import java.text.CharacterIterator;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J implements CharacterIterator {
    public final int gmzPK;
    public final CharSequence njNibPNp;
    public final int vo5p9AUA;
    public int zYD7SXW6;

    public Qq2TyU2J(CharSequence charSequence, int i10, int i11) {
        this.njNibPNp = charSequence;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i10;
    }

    @Override // java.text.CharacterIterator
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i10 = this.zYD7SXW6;
        return i10 == this.gmzPK ? CharCompanionObject.MAX_VALUE : this.njNibPNp.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.zYD7SXW6 = this.vo5p9AUA;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.vo5p9AUA;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.gmzPK;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.zYD7SXW6;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i10 = this.vo5p9AUA;
        int i11 = this.gmzPK;
        if (i10 == i11) {
            this.zYD7SXW6 = i11;
            return CharCompanionObject.MAX_VALUE;
        }
        int i12 = i11 - 1;
        this.zYD7SXW6 = i12;
        return this.njNibPNp.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i10 = this.zYD7SXW6 + 1;
        this.zYD7SXW6 = i10;
        int i11 = this.gmzPK;
        if (i10 < i11) {
            return this.njNibPNp.charAt(i10);
        }
        this.zYD7SXW6 = i11;
        return CharCompanionObject.MAX_VALUE;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i10 = this.zYD7SXW6;
        if (i10 <= this.vo5p9AUA) {
            return CharCompanionObject.MAX_VALUE;
        }
        int i11 = i10 - 1;
        this.zYD7SXW6 = i11;
        return this.njNibPNp.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i10) {
        int i11 = this.vo5p9AUA;
        if (i10 > this.gmzPK || i11 > i10) {
            throw new IllegalArgumentException("invalid position");
        }
        this.zYD7SXW6 = i10;
        return current();
    }
}
