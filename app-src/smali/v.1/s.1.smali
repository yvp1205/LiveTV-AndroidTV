.class public final synthetic Lv/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/g;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv/s;->j:I

    iput p2, p0, Lv/s;->k:I

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lv/s;->k:I

    .line 2
    .line 3
    check-cast p1, Lo/H;

    .line 4
    .line 5
    iget v1, p0, Lv/s;->j:I

    .line 6
    .line 7
    invoke-interface {p1, v1, v0}, Lo/H;->v(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
