###### Class v.a (v.a)
.class public final Lv/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I

.field public static final b:[I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x2

    new-array v0, v0, [I

    fill-array-data v0, :array_12

    sput-object v0, Lv/a;->a:[I

    const/4 v0, 0x7

    new-array v0, v0, [I

    fill-array-data v0, :array_1a

    sput-object v0, Lv/a;->b:[I

    return-void

    nop

    :array_12
    .array-data 4
        0x7f040201
        0x7f04036a
    .end array-data

    :array_1a
    .array-data 4
        0x10100b3
        0x7f04020b
        0x7f04020c
        0x7f04020d
        0x7f04023e
        0x7f040248
        0x7f040249
    .end array-data
.end method
