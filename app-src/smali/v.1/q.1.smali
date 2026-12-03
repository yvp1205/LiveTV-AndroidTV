.class public final synthetic Lv/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/g;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lv/q;->j:I

    iput-object p3, p0, Lv/q;->l:Ljava/lang/Object;

    iput p1, p0, Lv/q;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lv/q;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lv/q;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lo/w;

    .line 9
    .line 10
    iget v1, p0, Lv/q;->k:I

    .line 11
    .line 12
    check-cast p1, Lo/H;

    .line 13
    .line 14
    invoke-interface {p1, v0, v1}, Lo/H;->z(Lo/w;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lv/q;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lv/b0;

    .line 21
    .line 22
    check-cast p1, Lo/H;

    .line 23
    .line 24
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 25
    .line 26
    iget v0, p0, Lv/q;->k:I

    .line 27
    .line 28
    invoke-interface {p1, v0}, Lo/H;->d(I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
