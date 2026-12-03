.class public final synthetic LE/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE/C;
.implements LO/o;
.implements LT/h;
.implements Ll1/c;
.implements Lr/c;
.implements Lt1/c;
.implements Lr/g;
.implements Ls/q;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LE/w;->j:I

    iput-object p1, p0, LE/w;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lw/a;LL/u;LI/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 2
    const/16 p1, 0x16

    iput p1, p0, LE/w;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LE/w;->k:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lw/a;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p3, p0, LE/w;->j:I

    iput-object p2, p0, LE/w;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lw/a;Ljava/lang/Object;J)V
    .locals 0

    .line 4
    const/16 p1, 0x17

    iput p1, p0, LE/w;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LE/w;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public J(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LE/w;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 9
    .line 10
    const-string v2, "handled"

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "Unable to unpack JSON message: "

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v2, "KeyEventChannel"

    .line 33
    .line 34
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    iget-object p1, v0, LE/w;->k:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, LM/d;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, LM/d;->c(Z)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public a(JLr/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC/p;

    .line 4
    .line 5
    iget-object v0, v0, LC/p;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, [LT/I;

    .line 8
    .line 9
    invoke-static {p1, p2, p3, v0}, LT/b;->f(JLr/o;[LT/I;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, LE/w;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LS0/F;

    .line 9
    .line 10
    check-cast p1, Lq0/a;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lq0/h;

    .line 19
    .line 20
    check-cast p1, Lq0/a;

    .line 21
    .line 22
    new-instance v1, Lq0/g;

    .line 23
    .line 24
    iget-wide v2, p1, Lq0/a;->b:J

    .line 25
    .line 26
    iget-object v4, p1, Lq0/a;->a:LS0/I;

    .line 27
    .line 28
    iget-wide v5, p1, Lq0/a;->c:J

    .line 29
    .line 30
    invoke-static {v5, v6, v4}, Lk1/c;->g(JLS0/I;)[B

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-direct {v1, v2, v3, v4}, Lq0/g;-><init>(J[B)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v0, Lq0/h;->c:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    iget-wide v2, v0, Lq0/h;->j:J

    .line 43
    .line 44
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    cmp-long v4, v2, v4

    .line 50
    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    iget-wide v4, p1, Lq0/a;->b:J

    .line 54
    .line 55
    cmp-long p1, v4, v2

    .line 56
    .line 57
    if-ltz p1, :cond_1

    .line 58
    .line 59
    :cond_0
    invoke-virtual {v0, v1}, Lq0/h;->b(Lq0/g;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, LE/w;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    check-cast p1, Lw/h;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LI/g;

    .line 15
    .line 16
    check-cast p1, Lw/h;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget v0, v0, LI/g;->a:I

    .line 22
    .line 23
    iput v0, p1, Lw/h;->v:I

    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_2
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lo/E;

    .line 29
    .line 30
    check-cast p1, Lw/h;

    .line 31
    .line 32
    iput-object v0, p1, Lw/h;->n:Lo/E;

    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_3
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lv/g;

    .line 38
    .line 39
    check-cast p1, Lw/h;

    .line 40
    .line 41
    iget v1, p1, Lw/h;->x:I

    .line 42
    .line 43
    iget v2, v0, Lv/g;->g:I

    .line 44
    .line 45
    add-int/2addr v1, v2

    .line 46
    iput v1, p1, Lw/h;->x:I

    .line 47
    .line 48
    iget v1, p1, Lw/h;->y:I

    .line 49
    .line 50
    iget v0, v0, Lv/g;->e:I

    .line 51
    .line 52
    add-int/2addr v1, v0

    .line 53
    iput v1, p1, Lw/h;->y:I

    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_4
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Ljava/util/List;

    .line 59
    .line 60
    check-cast p1, Lo/H;

    .line 61
    .line 62
    invoke-interface {p1, v0}, Lo/H;->m(Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_5
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lo/B;

    .line 69
    .line 70
    check-cast p1, Lo/H;

    .line 71
    .line 72
    invoke-interface {p1, v0}, Lo/H;->C(Lo/B;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_6
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, Lv/A;

    .line 79
    .line 80
    check-cast p1, Lo/H;

    .line 81
    .line 82
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 83
    .line 84
    iget-object v0, v0, Lv/D;->K:Lo/z;

    .line 85
    .line 86
    invoke-interface {p1, v0}, Lo/H;->b(Lo/z;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_7
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Lq/c;

    .line 93
    .line 94
    check-cast p1, Lo/H;

    .line 95
    .line 96
    invoke-interface {p1, v0}, Lo/H;->x(Lq/c;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_8
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Lo/c;

    .line 103
    .line 104
    check-cast p1, Lo/H;

    .line 105
    .line 106
    invoke-interface {p1, v0}, Lo/H;->f(Lo/c;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_9
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Lo/z;

    .line 113
    .line 114
    check-cast p1, Lo/H;

    .line 115
    .line 116
    invoke-interface {p1, v0}, Lo/H;->b(Lo/z;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public c(Landroid/view/View;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Ljava/lang/Class;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v3, v1, :cond_1

    .line 9
    .line 10
    aget-object v4, v0, v3

    .line 11
    .line 12
    invoke-virtual {v4, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2
.end method

.method public d(Ljava/lang/Object;)I
    .locals 4

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo/n;

    .line 4
    .line 5
    check-cast p1, LE/q;

    .line 6
    .line 7
    iget-object v1, p1, LE/q;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, v0, Lo/n;->n:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-static {v0}, LE/D;->b(Lo/n;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return v3

    .line 30
    :cond_1
    :goto_0
    invoke-virtual {p1, v0, v3}, LE/q;->c(Lo/n;Z)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_2
    return v3
.end method

.method public e(ILo/P;[I)LS0/Z;
    .locals 7

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v5, v0

    .line 4
    check-cast v5, LO/j;

    .line 5
    .line 6
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v4, v1

    .line 12
    :goto_0
    iget v1, p2, Lo/P;->a:I

    .line 13
    .line 14
    if-ge v4, v1, :cond_0

    .line 15
    .line 16
    new-instance v1, LO/g;

    .line 17
    .line 18
    aget v6, p3, v4

    .line 19
    .line 20
    move v2, p1

    .line 21
    move-object v3, p2

    .line 22
    invoke-direct/range {v1 .. v6}, LO/g;-><init>(ILo/P;ILO/j;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v4, v4, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public p(J)J
    .locals 9

    .line 1
    iget-object v0, p0, LE/w;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/u;

    .line 4
    .line 5
    iget v1, v0, LT/u;->e:I

    .line 6
    .line 7
    int-to-long v1, v1

    .line 8
    mul-long/2addr p1, v1

    .line 9
    const-wide/32 v1, 0xf4240

    .line 10
    .line 11
    .line 12
    div-long v3, p1, v1

    .line 13
    .line 14
    iget-wide p1, v0, LT/u;->j:J

    .line 15
    .line 16
    const-wide/16 v0, 0x1

    .line 17
    .line 18
    sub-long v7, p1, v0

    .line 19
    .line 20
    const-wide/16 v5, 0x0

    .line 21
    .line 22
    invoke-static/range {v3 .. v8}, Lr/w;->j(JJJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method
