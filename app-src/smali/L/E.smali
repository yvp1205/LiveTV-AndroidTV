.class public final synthetic LL/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:LA/f;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:LI/g;


# direct methods
.method public synthetic constructor <init>(LA/f;Ljava/lang/Object;LI/g;I)V
    .locals 0

    .line 1
    iput p4, p0, LL/E;->j:I

    iput-object p1, p0, LL/E;->k:LA/f;

    iput-object p2, p0, LL/E;->l:Ljava/lang/Object;

    iput-object p3, p0, LL/E;->m:LI/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, LL/E;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL/E;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LL/C;

    .line 9
    .line 10
    check-cast p1, LL/I;

    .line 11
    .line 12
    iget-object v1, p0, LL/E;->k:LA/f;

    .line 13
    .line 14
    iget v1, v1, LA/f;->a:I

    .line 15
    .line 16
    iget-object v2, p0, LL/E;->m:LI/g;

    .line 17
    .line 18
    invoke-interface {p1, v1, v0, v2}, LL/I;->A(ILL/C;LI/g;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LL/E;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LL/u;

    .line 25
    .line 26
    check-cast p1, LL/I;

    .line 27
    .line 28
    iget-object v1, p0, LL/E;->k:LA/f;

    .line 29
    .line 30
    iget v2, v1, LA/f;->a:I

    .line 31
    .line 32
    iget-object v1, v1, LA/f;->b:LL/C;

    .line 33
    .line 34
    iget-object v3, p0, LL/E;->m:LI/g;

    .line 35
    .line 36
    invoke-interface {p1, v2, v1, v0, v3}, LL/I;->u(ILL/C;LL/u;LI/g;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, LL/E;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, LL/u;

    .line 43
    .line 44
    check-cast p1, LL/I;

    .line 45
    .line 46
    iget-object v1, p0, LL/E;->k:LA/f;

    .line 47
    .line 48
    iget v2, v1, LA/f;->a:I

    .line 49
    .line 50
    iget-object v1, v1, LA/f;->b:LL/C;

    .line 51
    .line 52
    iget-object v3, p0, LL/E;->m:LI/g;

    .line 53
    .line 54
    invoke-interface {p1, v2, v1, v0, v3}, LL/I;->s(ILL/C;LL/u;LI/g;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_2
    iget-object v0, p0, LL/E;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, LL/u;

    .line 61
    .line 62
    check-cast p1, LL/I;

    .line 63
    .line 64
    iget-object v1, p0, LL/E;->k:LA/f;

    .line 65
    .line 66
    iget v2, v1, LA/f;->a:I

    .line 67
    .line 68
    iget-object v1, v1, LA/f;->b:LL/C;

    .line 69
    .line 70
    iget-object v3, p0, LL/E;->m:LI/g;

    .line 71
    .line 72
    invoke-interface {p1, v2, v1, v0, v3}, LL/I;->r(ILL/C;LL/u;LI/g;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
