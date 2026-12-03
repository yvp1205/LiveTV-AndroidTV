.class public final Lq1/c;
.super LZ/d;
.source "SourceFile"


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, Lq1/c;->b:I

    invoke-direct {p0, p1}, LZ/d;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()Lo/w;
    .locals 15

    .line 1
    iget v0, p0, Lq1/c;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LT/s;

    .line 7
    .line 8
    invoke-direct {v0}, LT/s;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lk1/c;

    .line 12
    .line 13
    invoke-direct {v1}, Lk1/c;-><init>()V

    .line 14
    .line 15
    .line 16
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    sget-object v7, LS0/Z;->n:LS0/Z;

    .line 19
    .line 20
    new-instance v1, Lo/r;

    .line 21
    .line 22
    invoke-direct {v1}, Lo/r;-><init>()V

    .line 23
    .line 24
    .line 25
    sget-object v14, Lo/u;->a:Lo/u;

    .line 26
    .line 27
    iget-object v2, p0, LZ/d;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    move-object v3, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    goto :goto_0

    .line 41
    :goto_1
    const/4 v5, 0x0

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    new-instance v2, Lo/t;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    invoke-direct/range {v2 .. v9}, Lo/t;-><init>(Landroid/net/Uri;Ljava/lang/String;Le1/d;Ljava/util/List;LS0/I;J)V

    .line 53
    .line 54
    .line 55
    move-object v11, v2

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    move-object v11, v5

    .line 58
    :goto_2
    new-instance v8, Lo/w;

    .line 59
    .line 60
    new-instance v10, Lo/q;

    .line 61
    .line 62
    invoke-direct {v10, v0}, Lo/p;-><init>(LT/s;)V

    .line 63
    .line 64
    .line 65
    new-instance v12, Lo/s;

    .line 66
    .line 67
    invoke-direct {v12, v1}, Lo/s;-><init>(Lo/r;)V

    .line 68
    .line 69
    .line 70
    sget-object v13, Lo/z;->B:Lo/z;

    .line 71
    .line 72
    const-string v9, ""

    .line 73
    .line 74
    invoke-direct/range {v8 .. v14}, Lo/w;-><init>(Ljava/lang/String;Lo/q;Lo/t;Lo/s;Lo/z;Lo/u;)V

    .line 75
    .line 76
    .line 77
    return-object v8

    .line 78
    :pswitch_0
    new-instance v0, LT/s;

    .line 79
    .line 80
    invoke-direct {v0}, LT/s;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v1, Lk1/c;

    .line 84
    .line 85
    invoke-direct {v1}, Lk1/c;-><init>()V

    .line 86
    .line 87
    .line 88
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 89
    .line 90
    sget-object v7, LS0/Z;->n:LS0/Z;

    .line 91
    .line 92
    new-instance v1, Lo/r;

    .line 93
    .line 94
    invoke-direct {v1}, Lo/r;-><init>()V

    .line 95
    .line 96
    .line 97
    sget-object v14, Lo/u;->a:Lo/u;

    .line 98
    .line 99
    iget-object v2, p0, LZ/d;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Ljava/lang/String;

    .line 102
    .line 103
    if-nez v2, :cond_2

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    :goto_3
    move-object v3, v2

    .line 107
    goto :goto_4

    .line 108
    :cond_2
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    goto :goto_3

    .line 113
    :goto_4
    const/4 v5, 0x0

    .line 114
    if-eqz v3, :cond_3

    .line 115
    .line 116
    new-instance v2, Lo/t;

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    invoke-direct/range {v2 .. v9}, Lo/t;-><init>(Landroid/net/Uri;Ljava/lang/String;Le1/d;Ljava/util/List;LS0/I;J)V

    .line 125
    .line 126
    .line 127
    move-object v11, v2

    .line 128
    goto :goto_5

    .line 129
    :cond_3
    move-object v11, v5

    .line 130
    :goto_5
    new-instance v8, Lo/w;

    .line 131
    .line 132
    new-instance v10, Lo/q;

    .line 133
    .line 134
    invoke-direct {v10, v0}, Lo/p;-><init>(LT/s;)V

    .line 135
    .line 136
    .line 137
    new-instance v12, Lo/s;

    .line 138
    .line 139
    invoke-direct {v12, v1}, Lo/s;-><init>(Lo/r;)V

    .line 140
    .line 141
    .line 142
    sget-object v13, Lo/z;->B:Lo/z;

    .line 143
    .line 144
    const-string v9, ""

    .line 145
    .line 146
    invoke-direct/range {v8 .. v14}, Lo/w;-><init>(Ljava/lang/String;Lo/q;Lo/t;Lo/s;Lo/z;Lo/u;)V

    .line 147
    .line 148
    .line 149
    return-object v8

    .line 150
    nop

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Landroid/content/Context;)LL/B;
    .locals 1

    .line 1
    iget v0, p0, Lq1/c;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroidx/media3/exoplayer/rtsp/RtspMediaSource$Factory;

    .line 7
    .line 8
    invoke-direct {p1}, Landroidx/media3/exoplayer/rtsp/RtspMediaSource$Factory;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_0
    new-instance v0, LL/q;

    .line 13
    .line 14
    invoke-direct {v0, p1}, LL/q;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
