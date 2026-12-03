.class public final synthetic Lv/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/g;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lv/b0;


# direct methods
.method public synthetic constructor <init>(Lv/b0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lv/r;->j:I

    iput-object p1, p0, Lv/r;->k:Lv/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lv/r;->j:I

    .line 2
    .line 3
    check-cast p1, Lo/H;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 9
    .line 10
    iget-object v0, v0, Lv/b0;->i:LO/x;

    .line 11
    .line 12
    iget-object v0, v0, LO/x;->d:Lo/V;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lo/H;->e(Lo/V;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 19
    .line 20
    iget-object v0, v0, Lv/b0;->f:Lv/m;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lo/H;->y(Lo/E;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 27
    .line 28
    iget-object v0, v0, Lv/b0;->f:Lv/m;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lo/H;->h(Lo/E;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_2
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 35
    .line 36
    iget-object v0, v0, Lv/b0;->o:Lo/F;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lo/H;->n(Lo/F;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_3
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 43
    .line 44
    invoke-virtual {v0}, Lv/b0;->k()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-interface {p1, v0}, Lo/H;->D(Z)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_4
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 53
    .line 54
    iget v0, v0, Lv/b0;->n:I

    .line 55
    .line 56
    invoke-interface {p1, v0}, Lo/H;->a(I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_5
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 61
    .line 62
    iget-boolean v1, v0, Lv/b0;->l:Z

    .line 63
    .line 64
    iget v0, v0, Lv/b0;->m:I

    .line 65
    .line 66
    invoke-interface {p1, v0, v1}, Lo/H;->p(IZ)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_6
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 71
    .line 72
    iget v0, v0, Lv/b0;->e:I

    .line 73
    .line 74
    invoke-interface {p1, v0}, Lo/H;->t(I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_7
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 79
    .line 80
    iget-boolean v1, v0, Lv/b0;->l:Z

    .line 81
    .line 82
    iget v0, v0, Lv/b0;->e:I

    .line 83
    .line 84
    invoke-interface {p1, v0, v1}, Lo/H;->o(IZ)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_8
    iget-object v0, p0, Lv/r;->k:Lv/b0;

    .line 89
    .line 90
    iget-boolean v1, v0, Lv/b0;->g:Z

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    iget-boolean v0, v0, Lv/b0;->g:Z

    .line 96
    .line 97
    invoke-interface {p1, v0}, Lo/H;->k(Z)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
