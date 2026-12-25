package com.saterskog.cell_lab;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class Food implements Parcelable, Serializable {
    static final Parcelable.Creator<Food> g = new Parcelable.Creator<Food>() { // from class: com.saterskog.cell_lab.Food.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Food[] newArray(int i) {
            return new Food[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Food createFromParcel(Parcel parcel) {
            return new Food(parcel);
        }
    };
    float a;
    float b;
    float c;
    float d;
    float e;
    float f;

    Food(Parcel parcel) {
        this.a = parcel.readFloat();
        this.b = parcel.readFloat();
        this.c = parcel.readFloat();
        this.d = parcel.readFloat();
        this.e = parcel.readFloat();
        this.f = parcel.readFloat();
    }

    public Food() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
    }

    public final void a(Food food) {
        this.a = food.a;
        this.b = food.b;
        this.c = food.c;
        this.d = food.d;
        this.e = food.e;
        this.f = food.f;
    }
}
