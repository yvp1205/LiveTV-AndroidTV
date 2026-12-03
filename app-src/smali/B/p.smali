.class public final synthetic LB/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB/p;->j:I

    iput-object p2, p0, LB/p;->k:Ljava/lang/Object;

    iput-object p3, p0, LB/p;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LB/p;->j:I

    iput-object p1, p0, LB/p;->k:Ljava/lang/Object;

    iput-object p2, p0, LB/p;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    move-object/from16 v1, p0

    iget v0, v1, LB/p;->j:I

    const/4 v2, 0x0

    const/4 v5, -0x1

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v8, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, Lx/x;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, LT/d;

    .line 1
    iget-object v0, v0, Lx/x;->j:Ljava/lang/Object;

    check-cast v0, Lx/y;

    .line 2
    iget-object v0, v0, Lx/y;->M0:LR/y;

    .line 3
    iget-object v3, v0, LR/y;->a:Landroid/os/Handler;

    if-eqz v3, :cond_0

    .line 4
    new-instance v4, Lx/g;

    invoke-direct {v4, v0, v2, v6}, Lx/g;-><init>(LR/y;Ljava/lang/Object;I)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void

    .line 5
    :pswitch_0
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LR/y;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, Lv/g;

    .line 6
    monitor-enter v2

    .line 7
    monitor-exit v2

    .line 8
    iget-object v0, v0, LR/y;->b:Lv/A;

    sget v2, Lr/w;->a:I

    .line 9
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 10
    iget-object v0, v0, Lv/D;->r:Lw/c;

    .line 11
    iget-object v2, v0, Lw/c;->d:LE/l;

    .line 12
    iget-object v2, v2, LE/l;->e:Ljava/lang/Object;

    check-cast v2, LL/C;

    .line 13
    invoke-virtual {v0, v2}, Lw/c;->F(LL/C;)Lw/a;

    move-result-object v2

    .line 14
    new-instance v3, Lv/t;

    const/16 v4, 0x18

    invoke-direct {v3, v4}, Lv/t;-><init>(I)V

    const/16 v4, 0x3f5

    invoke-virtual {v0, v2, v4, v3}, Lw/c;->J(Lw/a;ILr/g;)V

    return-void

    .line 15
    :pswitch_1
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Lv/D;

    iget-object v0, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v0, Lv/G;

    .line 16
    iget v2, v9, Lv/D;->D:I

    iget v6, v0, Lv/G;->a:I

    sub-int/2addr v2, v6

    iput v2, v9, Lv/D;->D:I

    .line 17
    iget-boolean v6, v0, Lv/G;->c:Z

    if-eqz v6, :cond_1

    .line 18
    iget v6, v0, Lv/G;->d:I

    iput v6, v9, Lv/D;->E:I

    .line 19
    iput-boolean v8, v9, Lv/D;->F:Z

    :cond_1
    if-nez v2, :cond_b

    .line 20
    iget-object v2, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v2, Lv/b0;

    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 21
    iget-object v6, v9, Lv/D;->b0:Lv/b0;

    iget-object v6, v6, Lv/b0;->a:Lo/O;

    invoke-virtual {v6}, Lo/O;->p()Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v2}, Lo/O;->p()Z

    move-result v6

    if-eqz v6, :cond_2

    .line 22
    iput v5, v9, Lv/D;->c0:I

    const-wide/16 v5, 0x0

    .line 23
    iput-wide v5, v9, Lv/D;->d0:J

    .line 24
    :cond_2
    invoke-virtual {v2}, Lo/O;->p()Z

    move-result v5

    if-nez v5, :cond_4

    .line 25
    move-object v5, v2

    check-cast v5, Lv/f0;

    .line 26
    iget-object v5, v5, Lv/f0;->h:[Lo/O;

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 27
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    iget-object v10, v9, Lv/D;->o:Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v10

    if-ne v6, v10, :cond_3

    move v6, v8

    goto :goto_0

    :cond_3
    move v6, v7

    :goto_0
    invoke-static {v6}, Lr/k;->g(Z)V

    move v6, v7

    .line 28
    :goto_1
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-ge v6, v10, :cond_4

    .line 29
    iget-object v10, v9, Lv/D;->o:Ljava/util/ArrayList;

    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lv/C;

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lo/O;

    .line 30
    iput-object v11, v10, Lv/C;->b:Lo/O;

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 31
    :cond_4
    iget-boolean v5, v9, Lv/D;->F:Z

    if-eqz v5, :cond_a

    .line 32
    iget-object v5, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v5, Lv/b0;

    iget-object v5, v5, Lv/b0;->b:LL/C;

    iget-object v6, v9, Lv/D;->b0:Lv/b0;

    iget-object v6, v6, Lv/b0;->b:LL/C;

    .line 33
    invoke-virtual {v5, v6}, LL/C;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    iget-object v5, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v5, Lv/b0;

    iget-wide v5, v5, Lv/b0;->d:J

    iget-object v10, v9, Lv/D;->b0:Lv/b0;

    iget-wide v10, v10, Lv/b0;->s:J

    cmp-long v5, v5, v10

    if-eqz v5, :cond_5

    goto :goto_2

    :cond_5
    move v8, v7

    :cond_6
    :goto_2
    if-eqz v8, :cond_9

    .line 34
    invoke-virtual {v2}, Lo/O;->p()Z

    move-result v3

    if-nez v3, :cond_8

    iget-object v3, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v3, Lv/b0;

    iget-object v3, v3, Lv/b0;->b:LL/C;

    invoke-virtual {v3}, LL/C;->b()Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_3

    .line 35
    :cond_7
    iget-object v3, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v3, Lv/b0;

    iget-object v4, v3, Lv/b0;->b:LL/C;

    iget-wide v5, v3, Lv/b0;->d:J

    .line 36
    iget-object v3, v4, LL/C;->a:Ljava/lang/Object;

    iget-object v4, v9, Lv/D;->n:Lo/M;

    invoke-virtual {v2, v3, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 37
    iget-wide v2, v4, Lo/M;->e:J

    add-long/2addr v5, v2

    move-wide v3, v5

    goto :goto_4

    .line 38
    :cond_8
    :goto_3
    iget-object v2, v0, Lv/G;->e:Ljava/lang/Object;

    check-cast v2, Lv/b0;

    iget-wide v2, v2, Lv/b0;->d:J

    move-wide v3, v2

    :goto_4
    move-wide v14, v3

    move v12, v8

    goto :goto_6

    :cond_9
    move v12, v8

    :goto_5
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_6

    :cond_a
    move v12, v7

    goto :goto_5

    .line 39
    :goto_6
    iput-boolean v7, v9, Lv/D;->F:Z

    .line 40
    iget-object v0, v0, Lv/G;->e:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Lv/b0;

    iget v13, v9, Lv/D;->E:I

    const/16 v16, -0x1

    const/4 v11, 0x1

    invoke-virtual/range {v9 .. v16}, Lv/D;->B(Lv/b0;IZIJI)V

    :cond_b
    return-void

    .line 41
    :pswitch_2
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, Lr/n;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, LP/f;

    .line 42
    invoke-virtual {v0}, Lr/n;->d()I

    move-result v0

    invoke-virtual {v2, v0}, LP/f;->a(I)V

    return-void

    .line 43
    :pswitch_3
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LR/y;

    iget-object v3, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v3, Lv/g;

    .line 44
    monitor-enter v3

    .line 45
    monitor-exit v3

    .line 46
    iget-object v0, v0, LR/y;->b:Lv/A;

    sget v4, Lr/w;->a:I

    .line 47
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 48
    iget-object v4, v0, Lv/D;->r:Lw/c;

    .line 49
    iget-object v5, v4, Lw/c;->d:LE/l;

    .line 50
    iget-object v5, v5, LE/l;->e:Ljava/lang/Object;

    check-cast v5, LL/C;

    .line 51
    invoke-virtual {v4, v5}, Lw/c;->F(LL/C;)Lw/a;

    move-result-object v5

    .line 52
    new-instance v6, LE/w;

    const/16 v7, 0x14

    invoke-direct {v6, v5, v3, v7}, LE/w;-><init>(Lw/a;Ljava/lang/Object;I)V

    const/16 v3, 0x3fc

    invoke-virtual {v4, v5, v3, v6}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 53
    iput-object v2, v0, Lv/D;->L:Lo/n;

    return-void

    .line 54
    :pswitch_4
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LR/y;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, Lo/n;

    .line 55
    iget-object v0, v0, LR/y;->b:Lv/A;

    sget v3, Lr/w;->a:I

    .line 56
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 57
    iput-object v2, v0, Lv/D;->L:Lo/n;

    .line 58
    iget-object v0, v0, Lv/D;->r:Lw/c;

    .line 59
    invoke-virtual {v0}, Lw/c;->I()Lw/a;

    move-result-object v2

    .line 60
    new-instance v3, Lv/t;

    const/16 v4, 0x1a

    invoke-direct {v3, v4}, Lv/t;-><init>(I)V

    const/16 v4, 0x3f9

    invoke-virtual {v0, v2, v4, v3}, Lw/c;->J(Lw/a;ILr/g;)V

    return-void

    .line 61
    :pswitch_5
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LR/y;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, Lo/Y;

    .line 62
    iget-object v0, v0, LR/y;->b:Lv/A;

    sget v3, Lr/w;->a:I

    .line 63
    iget-object v0, v0, Lv/A;->a:Lv/D;

    .line 64
    iput-object v2, v0, Lv/D;->Z:Lo/Y;

    .line 65
    iget-object v0, v0, Lv/D;->l:Lr/j;

    .line 66
    new-instance v3, Lv/y;

    invoke-direct {v3, v2}, Lv/y;-><init>(Lo/Y;)V

    const/16 v2, 0x19

    invoke-virtual {v0, v2, v3}, Lr/j;->e(ILr/g;)V

    return-void

    .line 67
    :pswitch_6
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LL/U;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, LT/C;

    .line 68
    invoke-virtual {v0, v2}, LL/U;->C(LT/C;)V

    return-void

    .line 69
    :pswitch_7
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, Lr/c;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    .line 70
    invoke-interface {v0, v2}, Lr/c;->accept(Ljava/lang/Object;)V

    return-void

    .line 71
    :pswitch_8
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LH/B;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, [B

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    :try_start_0
    iget-object v0, v0, LH/B;->j:Ljava/io/OutputStream;

    invoke-virtual {v0, v2}, Ljava/io/OutputStream;->write([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void

    .line 73
    :pswitch_9
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LC/d;

    iget-object v9, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v9, LS0/I;

    .line 74
    const-string v10, "application/sdp"

    const-string v11, "Accept"

    const-string v12, "CSeq"

    const-string v13, ""

    iget-object v14, v0, LC/d;->l:Ljava/lang/Object;

    check-cast v14, LH/q;

    .line 75
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    iget-object v15, v14, LH/q;->p:LH/p;

    iget-object v3, v14, LH/q;->o:Landroid/util/SparseArray;

    .line 77
    sget-object v4, LH/F;->b:Ljava/util/regex/Pattern;

    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v6, v17

    check-cast v6, Ljava/lang/CharSequence;

    invoke-virtual {v4, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    move-result v6

    const/16 v5, 0xa

    if-eqz v6, :cond_24

    .line 78
    const-string v6, "Transport"

    const-string v2, " "

    .line 79
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v7, v19

    check-cast v7, Ljava/lang/CharSequence;

    invoke-virtual {v4, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    .line 80
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    move-result v7

    invoke-static {v7}, Lr/k;->c(Z)V

    .line 81
    invoke-virtual {v4, v8}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v4

    .line 82
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    .line 84
    invoke-virtual {v9, v13}, LS0/I;->indexOf(Ljava/lang/Object;)I

    move-result v7

    if-lez v7, :cond_c

    move v13, v8

    goto :goto_7

    :cond_c
    const/4 v13, 0x0

    .line 85
    :goto_7
    invoke-static {v13}, Lr/k;->c(Z)V

    .line 86
    invoke-interface {v9, v8, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v13

    move/from16 v19, v8

    .line 87
    new-instance v8, LA/c;

    invoke-direct {v8, v5}, LA/c;-><init>(I)V

    invoke-virtual {v8, v13}, LA/c;->w(Ljava/util/List;)V

    .line 88
    new-instance v13, LH/r;

    invoke-direct {v13, v8}, LH/r;-><init>(LA/c;)V

    .line 89
    sget-object v8, LH/F;->h:Ljava/lang/String;

    .line 90
    new-instance v5, LP1/x;

    invoke-direct {v5, v8}, LP1/x;-><init>(Ljava/lang/String;)V

    add-int/lit8 v7, v7, 0x1

    .line 91
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v8

    invoke-interface {v9, v7, v8}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v7

    invoke-virtual {v5, v7}, LP1/x;->b(Ljava/util/List;)Ljava/lang/String;

    move-result-object v5

    .line 92
    invoke-virtual {v13, v12}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 93
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v7

    .line 95
    iget-object v8, v14, LH/q;->j:LA/c;

    .line 96
    invoke-virtual {v3, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LH/G;

    if-nez v9, :cond_d

    goto/16 :goto_17

    .line 97
    :cond_d
    invoke-virtual {v3, v7}, Landroid/util/SparseArray;->remove(I)V

    .line 98
    iget v3, v9, LH/G;->b:I

    const/16 v7, 0xc8

    if-eq v4, v7, :cond_18

    const/16 v7, 0x191

    if-eq v4, v7, :cond_13

    const/16 v0, 0x1cd

    if-eq v4, v0, :cond_11

    const/16 v0, 0x12d

    if-eq v4, v0, :cond_e

    const/16 v0, 0x12e

    if-eq v4, v0, :cond_e

    .line 99
    :try_start_1
    new-instance v0, LB/y;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    invoke-static {v3}, LH/F;->h(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 101
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 102
    invoke-static {v14, v0}, LH/q;->a(LH/q;LB/y;)V

    goto/16 :goto_17

    :catch_1
    move-exception v0

    goto/16 :goto_12

    :catch_2
    move-exception v0

    goto/16 :goto_12

    .line 103
    :cond_e
    iget v0, v14, LH/q;->x:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_f

    const/4 v0, 0x0

    .line 104
    iput v0, v14, LH/q;->x:I

    .line 105
    :cond_f
    const-string v0, "Location"

    invoke-virtual {v13, v0}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_10

    .line 106
    const-string v0, "Redirection without new location."

    const/4 v2, 0x0

    invoke-virtual {v8, v0, v2}, LA/c;->I(Ljava/lang/String;Ljava/io/IOException;)V

    goto/16 :goto_17

    .line 107
    :cond_10
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 108
    invoke-static {v0}, LH/F;->f(Landroid/net/Uri;)Landroid/net/Uri;

    move-result-object v2

    .line 109
    iput-object v2, v14, LH/q;->q:Landroid/net/Uri;

    .line 110
    invoke-static {v0}, LH/F;->d(Landroid/net/Uri;)LH/D;

    move-result-object v0

    .line 111
    iput-object v0, v14, LH/q;->s:LH/D;

    .line 112
    iget-object v0, v14, LH/q;->q:Landroid/net/Uri;

    .line 113
    iget-object v2, v14, LH/q;->t:Ljava/lang/String;

    .line 114
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    filled-new-array {v11, v10}, [Ljava/lang/Object;

    move-result-object v3

    move/from16 v5, v19

    const/4 v4, 0x0

    .line 116
    invoke-static {v5, v3, v4}, LS0/e0;->b(I[Ljava/lang/Object;LH/p;)LS0/e0;

    move-result-object v3

    const/4 v4, 0x2

    .line 117
    invoke-virtual {v15, v4, v2, v3, v0}, LH/p;->e(ILjava/lang/String;Ljava/util/Map;Landroid/net/Uri;)LH/G;

    move-result-object v0

    .line 118
    invoke-virtual {v15, v0}, LH/p;->h(LH/G;)V

    goto/16 :goto_17

    .line 119
    :cond_11
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    invoke-static {v3}, LH/F;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 121
    iget-object v2, v9, LH/G;->c:LH/r;

    .line 122
    invoke-virtual {v2, v6}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 123
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v4, 0xa

    if-ne v3, v4, :cond_12

    .line 124
    const-string v3, "TCP"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_12

    .line 125
    new-instance v2, LH/x;

    .line 126
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    goto :goto_8

    .line 127
    :cond_12
    new-instance v2, LB/y;

    .line 128
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 129
    :goto_8
    invoke-static {v14, v2}, LH/q;->a(LH/q;LB/y;)V

    goto/16 :goto_17

    .line 130
    :cond_13
    iget-object v0, v14, LH/q;->s:LH/D;

    if-eqz v0, :cond_17

    .line 131
    iget-boolean v0, v14, LH/q;->z:Z

    if-nez v0, :cond_17

    .line 132
    const-string v0, "WWW-Authenticate"

    .line 133
    iget-object v2, v13, LH/r;->a:LS0/J;

    .line 134
    invoke-static {v0}, LH/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, LS0/J;->d(Ljava/lang/String;)LS0/I;

    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_16

    const/4 v7, 0x0

    .line 136
    :goto_9
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v2

    if-ge v7, v2, :cond_15

    .line 137
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, LH/F;->e(Ljava/lang/String;)Lr/n;

    move-result-object v2

    .line 138
    iput-object v2, v14, LH/q;->w:Lr/n;

    .line 139
    iget v2, v2, Lr/n;->a:I

    const/4 v4, 0x2

    if-ne v2, v4, :cond_14

    goto :goto_a

    :cond_14
    add-int/lit8 v7, v7, 0x1

    goto :goto_9

    .line 140
    :cond_15
    :goto_a
    invoke-virtual {v15}, LH/p;->g()V

    const/4 v5, 0x1

    .line 141
    iput-boolean v5, v14, LH/q;->z:Z

    goto/16 :goto_17

    .line 142
    :cond_16
    const-string v0, "Missing WWW-Authenticate header in a 401 response."

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lo/D;->b(Ljava/lang/String;Ljava/lang/Exception;)Lo/D;

    move-result-object v0

    throw v0

    .line 143
    :cond_17
    new-instance v0, LB/y;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    invoke-static {v3}, LH/F;->h(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 145
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 146
    invoke-static {v14, v0}, LH/q;->a(LH/q;LB/y;)V

    goto/16 :goto_17

    :cond_18
    packed-switch v3, :pswitch_data_1

    .line 147
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    .line 148
    :pswitch_a
    const-string v0, "Session"

    invoke-virtual {v13, v0}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 149
    invoke-virtual {v13, v6}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_1a

    if-eqz v2, :cond_1a

    .line 150
    invoke-static {v0}, LH/F;->c(Ljava/lang/String;)LH/E;

    move-result-object v0

    .line 151
    iget v2, v14, LH/q;->x:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_19

    const/4 v7, 0x1

    goto :goto_b

    :cond_19
    const/4 v7, 0x0

    .line 152
    :goto_b
    invoke-static {v7}, Lr/k;->g(Z)V

    const/4 v5, 0x1

    .line 153
    iput v5, v14, LH/q;->x:I

    .line 154
    iget-object v2, v0, LH/E;->k:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    .line 155
    iput-object v2, v14, LH/q;->t:Ljava/lang/String;

    .line 156
    iget-wide v2, v0, LH/E;->j:J

    .line 157
    iput-wide v2, v14, LH/q;->u:J

    .line 158
    invoke-virtual {v14}, LH/q;->b()V

    goto/16 :goto_17

    .line 159
    :cond_1a
    const-string v0, "Missing mandatory session or transport header"

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lo/D;->b(Ljava/lang/String;Ljava/lang/Exception;)Lo/D;

    move-result-object v0

    throw v0

    .line 160
    :pswitch_b
    const-string v0, "Range"

    invoke-virtual {v13, v0}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1b

    .line 161
    sget-object v0, LH/H;->c:LH/H;

    goto :goto_c

    .line 162
    :cond_1b
    invoke-static {v0}, LH/H;->a(Ljava/lang/String;)LH/H;

    move-result-object v0
    :try_end_1
    .catch Lo/D; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 163
    :goto_c
    :try_start_2
    const-string v2, "RTP-Info"

    invoke-virtual {v13, v2}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1c

    .line 164
    sget-object v2, LS0/I;->k:LS0/G;

    .line 165
    sget-object v2, LS0/Z;->n:LS0/Z;

    goto :goto_d

    .line 166
    :cond_1c
    iget-object v3, v14, LH/q;->q:Landroid/net/Uri;

    .line 167
    invoke-static {v3, v2}, LH/I;->a(Landroid/net/Uri;Ljava/lang/String;)LS0/Z;

    move-result-object v2
    :try_end_2
    .catch Lo/D; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_d

    .line 168
    :catch_3
    :try_start_3
    sget-object v2, LS0/I;->k:LS0/G;

    .line 169
    sget-object v2, LS0/Z;->n:LS0/Z;

    .line 170
    :goto_d
    invoke-static {v2}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    move-result-object v2

    .line 171
    iget v3, v14, LH/q;->x:I

    const/4 v5, 0x1

    const/4 v4, 0x2

    if-eq v3, v5, :cond_1e

    if-ne v3, v4, :cond_1d

    goto :goto_e

    :cond_1d
    const/4 v7, 0x0

    goto :goto_f

    :cond_1e
    :goto_e
    const/4 v7, 0x1

    .line 172
    :goto_f
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 173
    iput v4, v14, LH/q;->x:I

    .line 174
    iget-object v3, v14, LH/q;->v:LH/o;

    if-nez v3, :cond_20

    .line 175
    new-instance v3, LH/o;

    .line 176
    iget-wide v4, v14, LH/q;->u:J

    const-wide/16 v6, 0x2

    .line 177
    div-long/2addr v4, v6

    invoke-direct {v3, v14, v4, v5}, LH/o;-><init>(LH/q;J)V

    .line 178
    iput-object v3, v14, LH/q;->v:LH/o;

    .line 179
    iget-boolean v6, v3, LH/o;->l:Z

    if-eqz v6, :cond_1f

    goto :goto_10

    :cond_1f
    const/4 v6, 0x1

    .line 180
    iput-boolean v6, v3, LH/o;->l:Z

    .line 181
    iget-object v6, v3, LH/o;->j:Landroid/os/Handler;

    invoke-virtual {v6, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_20
    :goto_10
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 182
    iput-wide v3, v14, LH/q;->B:J

    .line 183
    iget-object v3, v14, LH/q;->k:LA/c;

    .line 184
    iget-wide v4, v0, LH/H;->a:J

    .line 185
    invoke-static {v4, v5}, Lr/w;->J(J)J

    move-result-wide v4

    .line 186
    invoke-virtual {v3, v4, v5, v2}, LA/c;->G(JLS0/I;)V

    goto/16 :goto_17

    .line 187
    :pswitch_c
    invoke-virtual {v0}, LC/d;->Z()V

    goto/16 :goto_17

    .line 188
    :pswitch_d
    const-string v0, "Public"

    .line 189
    invoke-virtual {v13, v0}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LH/F;->b(Ljava/lang/String;)LS0/Z;

    move-result-object v0

    .line 190
    invoke-static {v0}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    move-result-object v0

    .line 191
    iget-object v2, v14, LH/q;->v:LH/o;

    if-eqz v2, :cond_21

    goto/16 :goto_17

    .line 192
    :cond_21
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_23

    const/16 v18, 0x2

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, LS0/I;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    goto :goto_11

    .line 193
    :cond_22
    const-string v0, "DESCRIBE not supported."

    const/4 v2, 0x0

    invoke-virtual {v8, v0, v2}, LA/c;->I(Ljava/lang/String;Ljava/io/IOException;)V

    goto/16 :goto_17

    .line 194
    :cond_23
    :goto_11
    iget-object v0, v14, LH/q;->q:Landroid/net/Uri;

    .line 195
    iget-object v2, v14, LH/q;->t:Ljava/lang/String;

    .line 196
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    filled-new-array {v11, v10}, [Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    .line 198
    invoke-static {v5, v3, v4}, LS0/e0;->b(I[Ljava/lang/Object;LH/p;)LS0/e0;

    move-result-object v3

    const/4 v4, 0x2

    .line 199
    invoke-virtual {v15, v4, v2, v3, v0}, LH/p;->e(ILjava/lang/String;Ljava/util/Map;Landroid/net/Uri;)LH/G;

    move-result-object v0

    .line 200
    invoke-virtual {v15, v0}, LH/p;->h(LH/G;)V

    goto/16 :goto_17

    .line 201
    :pswitch_e
    new-instance v2, LC/d;

    .line 202
    invoke-static {v5}, LH/L;->a(Ljava/lang/String;)LH/K;

    move-result-object v3

    const/4 v4, 0x5

    invoke-direct {v2, v4, v13, v3}, LC/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 203
    invoke-virtual {v0, v2}, LC/d;->Y(LC/d;)V
    :try_end_3
    .catch Lo/D; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    goto/16 :goto_17

    .line 204
    :goto_12
    new-instance v2, LB/y;

    .line 205
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 206
    invoke-static {v14, v2}, LH/q;->a(LH/q;LB/y;)V

    goto/16 :goto_17

    .line 207
    :cond_24
    sget-object v0, LH/F;->a:Ljava/util/regex/Pattern;

    const/4 v2, 0x0

    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 208
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v2

    invoke-static {v2}, Lr/k;->c(Z)V

    const/4 v5, 0x1

    .line 209
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    .line 210
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    invoke-static {v2}, LH/F;->a(Ljava/lang/String;)I

    const/4 v4, 0x2

    .line 212
    invoke-virtual {v0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    .line 213
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 215
    invoke-virtual {v9, v13}, LS0/I;->indexOf(Ljava/lang/Object;)I

    move-result v0

    if-lez v0, :cond_25

    move/from16 v19, v5

    goto :goto_13

    :cond_25
    const/16 v19, 0x0

    .line 216
    :goto_13
    invoke-static/range {v19 .. v19}, Lr/k;->c(Z)V

    .line 217
    invoke-interface {v9, v5, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v2

    .line 218
    new-instance v3, LA/c;

    const/16 v4, 0xa

    invoke-direct {v3, v4}, LA/c;-><init>(I)V

    invoke-virtual {v3, v2}, LA/c;->w(Ljava/util/List;)V

    .line 219
    new-instance v2, LH/r;

    invoke-direct {v2, v3}, LH/r;-><init>(LA/c;)V

    .line 220
    sget-object v3, LH/F;->h:Ljava/lang/String;

    .line 221
    new-instance v4, LP1/x;

    invoke-direct {v4, v3}, LP1/x;-><init>(Ljava/lang/String;)V

    add-int/2addr v0, v5

    .line 222
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v3

    invoke-interface {v9, v0, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v4, v0}, LP1/x;->b(Ljava/util/List;)Ljava/lang/String;

    .line 223
    invoke-virtual {v2, v12}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 224
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 226
    new-instance v2, LH/p;

    new-instance v3, LA/c;

    .line 227
    iget-object v4, v15, LH/p;->l:Ljava/lang/Object;

    check-cast v4, LH/q;

    .line 228
    iget-object v5, v4, LH/q;->l:Ljava/lang/String;

    .line 229
    iget-object v6, v4, LH/q;->t:Ljava/lang/String;

    .line 230
    invoke-direct {v3, v0, v5, v6}, LA/c;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 231
    new-instance v5, LH/r;

    invoke-direct {v5, v3}, LH/r;-><init>(LA/c;)V

    .line 232
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/16 v3, 0x195

    .line 233
    iput v3, v2, LH/p;->j:I

    .line 234
    iput-object v5, v2, LH/p;->k:Ljava/lang/Object;

    .line 235
    iput-object v13, v2, LH/p;->l:Ljava/lang/Object;

    .line 236
    iget-object v5, v2, LH/p;->k:Ljava/lang/Object;

    check-cast v5, LH/r;

    iget v6, v2, LH/p;->j:I

    const-string v7, "CSeq"

    invoke-virtual {v5, v7}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_26

    const/4 v7, 0x1

    goto :goto_14

    :cond_26
    const/4 v7, 0x0

    :goto_14
    invoke-static {v7}, Lr/k;->c(Z)V

    .line 237
    new-instance v7, LS0/F;

    const/4 v8, 0x4

    .line 238
    invoke-direct {v7, v8}, LS0/C;-><init>(I)V

    const/16 v8, 0xc8

    if-eq v6, v8, :cond_30

    const/16 v8, 0x1cd

    if-eq v6, v8, :cond_2f

    const/16 v8, 0x1f4

    if-eq v6, v8, :cond_2e

    const/16 v8, 0x1f9

    if-eq v6, v8, :cond_2d

    const/16 v8, 0x12d

    if-eq v6, v8, :cond_2c

    const/16 v8, 0x12e

    if-eq v6, v8, :cond_2b

    const/16 v8, 0x190

    if-eq v6, v8, :cond_2a

    const/16 v8, 0x191

    if-eq v6, v8, :cond_29

    const/16 v8, 0x194

    if-eq v6, v8, :cond_28

    if-eq v6, v3, :cond_27

    packed-switch v6, :pswitch_data_2

    .line 239
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    .line 240
    :pswitch_f
    const-string v3, "Invalid Range"

    goto :goto_15

    .line 241
    :pswitch_10
    const-string v3, "Header Field Not Valid"

    goto :goto_15

    .line 242
    :pswitch_11
    const-string v3, "Method Not Valid In This State"

    goto :goto_15

    .line 243
    :pswitch_12
    const-string v3, "Session Not Found"

    goto :goto_15

    .line 244
    :cond_27
    const-string v3, "Method Not Allowed"

    goto :goto_15

    .line 245
    :cond_28
    const-string v3, "Not Found"

    goto :goto_15

    .line 246
    :cond_29
    const-string v3, "Unauthorized"

    goto :goto_15

    .line 247
    :cond_2a
    const-string v3, "Bad Request"

    goto :goto_15

    .line 248
    :cond_2b
    const-string v3, "Move Temporarily"

    goto :goto_15

    .line 249
    :cond_2c
    const-string v3, "Move Permanently"

    goto :goto_15

    .line 250
    :cond_2d
    const-string v3, "RTSP Version Not Supported"

    goto :goto_15

    .line 251
    :cond_2e
    const-string v3, "Internal Server Error"

    goto :goto_15

    .line 252
    :cond_2f
    const-string v3, "Unsupported Transport"

    goto :goto_15

    .line 253
    :cond_30
    const-string v3, "OK"

    .line 254
    :goto_15
    sget v8, Lr/w;->a:I

    .line 255
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "RTSP/1.0 "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    const-string v6, " "

    .line 257
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 258
    invoke-virtual {v7, v3}, LS0/C;->a(Ljava/lang/Object;)V

    .line 259
    iget-object v3, v5, LH/r;->a:LS0/J;

    .line 260
    iget-object v5, v3, LS0/J;->m:LS0/e0;

    .line 261
    invoke-virtual {v5}, LS0/e0;->d()LS0/M;

    move-result-object v5

    .line 262
    invoke-virtual {v5}, LS0/D;->g()LS0/n0;

    move-result-object v5

    :cond_31
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_32

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 263
    invoke-virtual {v3, v6}, LS0/J;->d(Ljava/lang/String;)LS0/I;

    move-result-object v8

    const/4 v9, 0x0

    .line 264
    :goto_16
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    move-result v10

    if-ge v9, v10, :cond_31

    .line 265
    const-string v10, "%s: %s"

    invoke-interface {v8, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    filled-new-array {v6, v11}, [Ljava/lang/Object;

    move-result-object v11

    .line 266
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v12, v10, v11}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    .line 267
    invoke-virtual {v7, v10}, LS0/C;->a(Ljava/lang/Object;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_16

    .line 268
    :cond_32
    const-string v3, ""

    .line 269
    invoke-virtual {v7, v3}, LS0/C;->a(Ljava/lang/Object;)V

    .line 270
    iget-object v2, v2, LH/p;->l:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    .line 271
    invoke-virtual {v7, v2}, LS0/C;->a(Ljava/lang/Object;)V

    .line 272
    invoke-virtual {v7}, LS0/F;->f()LS0/Z;

    move-result-object v2

    .line 273
    iget-object v3, v4, LH/q;->r:LH/C;

    .line 274
    invoke-virtual {v3, v2}, LH/C;->b(LS0/Z;)V

    .line 275
    iget v2, v15, LH/p;->j:I

    const/16 v19, 0x1

    add-int/lit8 v0, v0, 0x1

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v15, LH/p;->j:I

    :goto_17
    :pswitch_13
    return-void

    .line 276
    :pswitch_14
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LC/b;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, Landroid/net/Uri;

    const/4 v3, 0x0

    .line 277
    iput-boolean v3, v0, LC/b;->r:Z

    .line 278
    invoke-virtual {v0, v2}, LC/b;->e(Landroid/net/Uri;)V

    return-void

    .line 279
    :pswitch_15
    iget-object v0, v1, LB/p;->k:Ljava/lang/Object;

    check-cast v0, LB/u;

    iget-object v2, v1, LB/p;->l:Ljava/lang/Object;

    check-cast v2, LB/l;

    .line 280
    iget-object v0, v0, LB/u;->l:LA/c;

    iget-object v2, v2, LB/l;->v:Landroid/net/Uri;

    .line 281
    iget-object v0, v0, LA/c;->k:Ljava/lang/Object;

    check-cast v0, LB/m;

    .line 282
    iget-object v0, v0, LB/m;->k:LC/c;

    .line 283
    iget-object v0, v0, LC/c;->m:Ljava/util/HashMap;

    .line 284
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LC/b;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, LC/b;->d(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_9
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

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_13
        :pswitch_e
        :pswitch_13
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_a
        :pswitch_13
        :pswitch_13
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1c6
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch
.end method
