.class public final LA/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/d0;
.implements LC0/e;
.implements LD/c;
.implements LE/m;
.implements LP/j;
.implements LL/a0;
.implements LN1/d;
.implements LP/r;
.implements LN/a;
.implements LN/c;
.implements LR/z;
.implements Ll1/f;


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, LA/c;->j:I

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 4
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p1}, LC0/j;->a(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object p1

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    move-object p1, v0

    .line 9
    :goto_0
    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 10
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 11
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 13
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Lk1/c;

    const/4 v0, 0x5

    .line 15
    invoke-direct {p1, v0}, Lk1/c;-><init>(I)V

    .line 16
    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 17
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 19
    :sswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    :try_start_0
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    move-result-object p1

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 21
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Couldn\'t create XmlPullParserFactory instance"

    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 22
    :sswitch_6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance p1, LA/c;

    const/16 v0, 0x17

    .line 24
    invoke-direct {p1, v0}, LA/c;-><init>(I)V

    .line 25
    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 26
    :sswitch_7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    new-instance p1, LA0/a;

    const/4 v0, 0x3

    invoke-direct {p1, v0}, LA0/a;-><init>(I)V

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 28
    :sswitch_8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    .line 30
    :sswitch_9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    new-instance p1, LB/d;

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x0

    const/4 v2, 0x5

    .line 32
    invoke-direct {p1, v2, v0, v1}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 33
    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_9
        0x5 -> :sswitch_8
        0x7 -> :sswitch_7
        0xa -> :sswitch_6
        0xe -> :sswitch_5
        0xf -> :sswitch_4
        0x10 -> :sswitch_3
        0x12 -> :sswitch_2
        0x17 -> :sswitch_1
        0x1d -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LA/c;->j:I

    .line 34
    invoke-direct {p0, v0}, LA/c;-><init>(I)V

    .line 35
    const-string v0, "User-Agent"

    invoke-virtual {p0, v0, p2}, LA/c;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    const-string p2, "CSeq"

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LA/c;->u(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p3, :cond_0

    .line 37
    const-string p1, "Session"

    invoke-virtual {p0, p1, p3}, LA/c;->u(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LA/c;->j:I

    iput-object p1, p0, LA/c;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final E(LP/l;JJZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public static x(Le1/d;)LA/b;
    .locals 2

    .line 1
    new-instance v0, Ll1/n;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Ll1/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    throw p0
.end method


# virtual methods
.method public A()LA/d;
    .locals 1

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LA/d;

    .line 4
    .line 5
    return-object v0
.end method

.method public B(J)I
    .locals 4

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lq0/a;

    .line 17
    .line 18
    iget-wide v2, v2, Lq0/a;->b:J

    .line 19
    .line 20
    cmp-long v2, p1, v2

    .line 21
    .line 22
    if-gez v2, :cond_0

    .line 23
    .line 24
    return v1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public C()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, Lo/e;->a:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public F(LB/y;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    instance-of v1, p1, LH/x;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-boolean v1, v0, LH/v;->E:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, LH/v;->e(LH/v;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iput-object p1, v0, LH/v;->u:LB/y;

    .line 18
    .line 19
    return-void
.end method

.method public G(JLS0/I;)V
    .locals 11

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_0

    .line 17
    .line 18
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, LH/I;

    .line 23
    .line 24
    iget-object v3, v3, LH/I;->c:Landroid/net/Uri;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v2, v1

    .line 40
    :goto_1
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, LH/v;

    .line 43
    .line 44
    iget-object v3, v3, LH/v;->o:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    if-ge v2, v3, :cond_2

    .line 56
    .line 57
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, LH/v;

    .line 60
    .line 61
    iget-object v3, v3, LH/v;->o:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, LH/t;

    .line 68
    .line 69
    iget-object v3, v3, LH/t;->b:LH/g;

    .line 70
    .line 71
    iget-object v3, v3, LH/g;->k:LH/z;

    .line 72
    .line 73
    iget-object v3, v3, LH/z;->b:Landroid/net/Uri;

    .line 74
    .line 75
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_1

    .line 84
    .line 85
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v3, LH/v;

    .line 88
    .line 89
    iget-object v3, v3, LH/v;->p:LA/c;

    .line 90
    .line 91
    iget-object v3, v3, LA/c;->k:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v3, LH/y;

    .line 94
    .line 95
    iput-boolean v1, v3, LH/y;->v:Z

    .line 96
    .line 97
    invoke-virtual {v3}, LH/y;->w()V

    .line 98
    .line 99
    .line 100
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v3, LH/v;

    .line 103
    .line 104
    invoke-virtual {v3}, LH/v;->j()Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_1

    .line 109
    .line 110
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v3, LH/v;

    .line 113
    .line 114
    const/4 v6, 0x1

    .line 115
    iput-boolean v6, v3, LH/v;->z:Z

    .line 116
    .line 117
    iput-wide v4, v3, LH/v;->w:J

    .line 118
    .line 119
    iput-wide v4, v3, LH/v;->v:J

    .line 120
    .line 121
    iput-wide v4, v3, LH/v;->x:J

    .line 122
    .line 123
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    move v0, v1

    .line 127
    :goto_2
    invoke-virtual {p3}, Ljava/util/AbstractCollection;->size()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-ge v0, v2, :cond_9

    .line 132
    .line 133
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    check-cast v2, LH/I;

    .line 138
    .line 139
    iget-object v3, p0, LA/c;->k:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v3, LH/v;

    .line 142
    .line 143
    iget-object v6, v2, LH/I;->c:Landroid/net/Uri;

    .line 144
    .line 145
    iget-object v3, v3, LH/v;->n:Ljava/util/ArrayList;

    .line 146
    .line 147
    move v7, v1

    .line 148
    :goto_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-ge v7, v8, :cond_4

    .line 153
    .line 154
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    check-cast v8, LH/u;

    .line 159
    .line 160
    iget-boolean v8, v8, LH/u;->d:Z

    .line 161
    .line 162
    if-nez v8, :cond_3

    .line 163
    .line 164
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    check-cast v8, LH/u;

    .line 169
    .line 170
    iget-object v8, v8, LH/u;->a:LH/t;

    .line 171
    .line 172
    iget-object v9, v8, LH/t;->b:LH/g;

    .line 173
    .line 174
    iget-object v9, v9, LH/g;->k:LH/z;

    .line 175
    .line 176
    iget-object v9, v9, LH/z;->b:Landroid/net/Uri;

    .line 177
    .line 178
    invoke-virtual {v9, v6}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v9

    .line 182
    if-eqz v9, :cond_3

    .line 183
    .line 184
    iget-object v3, v8, LH/t;->b:LH/g;

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_4
    const/4 v3, 0x0

    .line 191
    :goto_4
    if-nez v3, :cond_5

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    iget-wide v6, v2, LH/I;->a:J

    .line 195
    .line 196
    cmp-long v8, v6, v4

    .line 197
    .line 198
    if-eqz v8, :cond_6

    .line 199
    .line 200
    iget-object v8, v3, LH/g;->q:LH/h;

    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    iget-boolean v8, v8, LH/h;->h:Z

    .line 206
    .line 207
    if-nez v8, :cond_6

    .line 208
    .line 209
    iget-object v8, v3, LH/g;->q:LH/h;

    .line 210
    .line 211
    iput-wide v6, v8, LH/h;->i:J

    .line 212
    .line 213
    :cond_6
    iget v6, v2, LH/I;->b:I

    .line 214
    .line 215
    iget-object v7, v3, LH/g;->q:LH/h;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    iget-boolean v7, v7, LH/h;->h:Z

    .line 221
    .line 222
    if-nez v7, :cond_7

    .line 223
    .line 224
    iget-object v7, v3, LH/g;->q:LH/h;

    .line 225
    .line 226
    iput v6, v7, LH/h;->j:I

    .line 227
    .line 228
    :cond_7
    iget-object v6, p0, LA/c;->k:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v6, LH/v;

    .line 231
    .line 232
    invoke-virtual {v6}, LH/v;->j()Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_8

    .line 237
    .line 238
    iget-object v6, p0, LA/c;->k:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v6, LH/v;

    .line 241
    .line 242
    iget-wide v7, v6, LH/v;->w:J

    .line 243
    .line 244
    iget-wide v9, v6, LH/v;->v:J

    .line 245
    .line 246
    cmp-long v6, v7, v9

    .line 247
    .line 248
    if-nez v6, :cond_8

    .line 249
    .line 250
    iget-wide v6, v2, LH/I;->a:J

    .line 251
    .line 252
    iput-wide p1, v3, LH/g;->t:J

    .line 253
    .line 254
    iput-wide v6, v3, LH/g;->u:J

    .line 255
    .line 256
    :cond_8
    :goto_5
    add-int/lit8 v0, v0, 0x1

    .line 257
    .line 258
    goto/16 :goto_2

    .line 259
    .line 260
    :cond_9
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast p1, LH/v;

    .line 263
    .line 264
    invoke-virtual {p1}, LH/v;->j()Z

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    if-eqz p1, :cond_b

    .line 269
    .line 270
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast p1, LH/v;

    .line 273
    .line 274
    iget-wide p2, p1, LH/v;->w:J

    .line 275
    .line 276
    iget-wide v0, p1, LH/v;->v:J

    .line 277
    .line 278
    cmp-long p2, p2, v0

    .line 279
    .line 280
    if-nez p2, :cond_a

    .line 281
    .line 282
    iput-wide v4, p1, LH/v;->w:J

    .line 283
    .line 284
    iput-wide v4, p1, LH/v;->v:J

    .line 285
    .line 286
    return-void

    .line 287
    :cond_a
    iput-wide v4, p1, LH/v;->w:J

    .line 288
    .line 289
    invoke-virtual {p1, v0, v1}, LH/v;->t(J)J

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_b
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast p1, LH/v;

    .line 296
    .line 297
    iget-wide p2, p1, LH/v;->x:J

    .line 298
    .line 299
    cmp-long v0, p2, v4

    .line 300
    .line 301
    if-eqz v0, :cond_c

    .line 302
    .line 303
    iget-boolean v0, p1, LH/v;->E:Z

    .line 304
    .line 305
    if-eqz v0, :cond_c

    .line 306
    .line 307
    invoke-virtual {p1, p2, p3}, LH/v;->t(J)J

    .line 308
    .line 309
    .line 310
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast p1, LH/v;

    .line 313
    .line 314
    iput-wide v4, p1, LH/v;->x:J

    .line 315
    .line 316
    :cond_c
    return-void
.end method

.method public H()V
    .locals 12

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LB/m;

    .line 4
    .line 5
    iget v1, v0, LB/m;->A:I

    .line 6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    iput v1, v0, LB/m;->A:I

    .line 10
    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, v0, LB/m;->C:[LB/u;

    .line 15
    .line 16
    array-length v2, v1

    .line 17
    const/4 v3, 0x0

    .line 18
    move v4, v3

    .line 19
    move v5, v4

    .line 20
    :goto_0
    if-ge v4, v2, :cond_1

    .line 21
    .line 22
    aget-object v6, v1, v4

    .line 23
    .line 24
    invoke-virtual {v6}, LB/u;->a()V

    .line 25
    .line 26
    .line 27
    iget-object v6, v6, LB/u;->R:LL/k0;

    .line 28
    .line 29
    iget v6, v6, LL/k0;->a:I

    .line 30
    .line 31
    add-int/2addr v5, v6

    .line 32
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-array v1, v5, [Lo/P;

    .line 36
    .line 37
    iget-object v2, v0, LB/m;->C:[LB/u;

    .line 38
    .line 39
    array-length v4, v2

    .line 40
    move v5, v3

    .line 41
    move v6, v5

    .line 42
    :goto_1
    if-ge v5, v4, :cond_3

    .line 43
    .line 44
    aget-object v7, v2, v5

    .line 45
    .line 46
    invoke-virtual {v7}, LB/u;->a()V

    .line 47
    .line 48
    .line 49
    iget-object v8, v7, LB/u;->R:LL/k0;

    .line 50
    .line 51
    iget v8, v8, LL/k0;->a:I

    .line 52
    .line 53
    move v9, v3

    .line 54
    :goto_2
    if-ge v9, v8, :cond_2

    .line 55
    .line 56
    add-int/lit8 v10, v6, 0x1

    .line 57
    .line 58
    invoke-virtual {v7}, LB/u;->a()V

    .line 59
    .line 60
    .line 61
    iget-object v11, v7, LB/u;->R:LL/k0;

    .line 62
    .line 63
    invoke-virtual {v11, v9}, LL/k0;->a(I)Lo/P;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    aput-object v11, v1, v6

    .line 68
    .line 69
    add-int/lit8 v9, v9, 0x1

    .line 70
    .line 71
    move v6, v10

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    new-instance v2, LL/k0;

    .line 77
    .line 78
    invoke-direct {v2, v1}, LL/k0;-><init>([Lo/P;)V

    .line 79
    .line 80
    .line 81
    iput-object v2, v0, LB/m;->B:LL/k0;

    .line 82
    .line 83
    iget-object v1, v0, LB/m;->z:LL/z;

    .line 84
    .line 85
    invoke-interface {v1, v0}, LL/z;->a(LL/A;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public I(Ljava/lang/String;Ljava/io/IOException;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    new-instance p2, Ljava/io/IOException;

    .line 8
    .line 9
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Ljava/io/IOException;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    move-object p2, v1

    .line 19
    :goto_0
    iput-object p2, v0, LH/v;->t:Ljava/io/IOException;

    .line 20
    .line 21
    return-void
.end method

.method public J(LA/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public K(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public L(LE/l;)LE/n;
    .locals 3

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, LA/c;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Landroid/content/Context;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/16 v2, 0x1c

    .line 19
    .line 20
    if-lt v0, v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "com.amazon.hardware.tv_screen"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    :goto_0
    iget-object v0, p1, LE/l;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lo/n;

    .line 37
    .line 38
    iget-object v0, v0, Lo/n;->n:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v0}, Lo/C;->h(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v2, "Creating an asynchronous MediaCodec adapter for track type "

    .line 47
    .line 48
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0}, Lr/w;->C(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "DMCodecAdapterFactory"

    .line 63
    .line 64
    invoke-static {v2, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v1, LC/d;

    .line 68
    .line 69
    invoke-direct {v1, v0}, LC/d;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, p1}, LC/d;->T(LE/l;)LE/d;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :cond_1
    new-instance v0, LB/k;

    .line 78
    .line 79
    const/4 v1, 0x7

    .line 80
    invoke-direct {v0, v1}, LB/k;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, LB/k;->L(LE/l;)LE/n;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1
.end method

.method public M(Lo/n;)I
    .locals 6

    .line 1
    iget-object v0, p1, Lo/n;->n:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_9

    .line 5
    .line 6
    invoke-static {v0}, Lo/C;->j(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget-object p1, p1, Lo/n;->n:Ljava/lang/String;

    .line 15
    .line 16
    sget v0, Lr/w;->a:I

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x4

    .line 26
    const/4 v4, 0x1

    .line 27
    const/4 v5, -0x1

    .line 28
    sparse-switch v2, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :sswitch_0
    const-string v2, "image/png"

    .line 33
    .line 34
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v5, 0x6

    .line 42
    goto :goto_0

    .line 43
    :sswitch_1
    const-string v2, "image/bmp"

    .line 44
    .line 45
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v5, 0x5

    .line 53
    goto :goto_0

    .line 54
    :sswitch_2
    const-string v2, "image/webp"

    .line 55
    .line 56
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move v5, v3

    .line 64
    goto :goto_0

    .line 65
    :sswitch_3
    const-string v2, "image/jpeg"

    .line 66
    .line 67
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_4

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    const/4 v5, 0x3

    .line 75
    goto :goto_0

    .line 76
    :sswitch_4
    const-string v2, "image/heif"

    .line 77
    .line 78
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_5

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_5
    const/4 v5, 0x2

    .line 86
    goto :goto_0

    .line 87
    :sswitch_5
    const-string v2, "image/heic"

    .line 88
    .line 89
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_6

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    move v5, v4

    .line 97
    goto :goto_0

    .line 98
    :sswitch_6
    const-string v2, "image/avif"

    .line 99
    .line 100
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_7

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_7
    move v5, v1

    .line 108
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :pswitch_0
    const/16 p1, 0x1a

    .line 113
    .line 114
    if-lt v0, p1, :cond_8

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_1
    const/16 p1, 0x22

    .line 118
    .line 119
    if-lt v0, p1, :cond_8

    .line 120
    .line 121
    :goto_1
    :pswitch_2
    invoke-static {v3, v1, v1, v1}, Lv/f;->f(IIII)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    return p1

    .line 126
    :cond_8
    :goto_2
    invoke-static {v4, v1, v1, v1}, Lv/f;->f(IIII)I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    return p1

    .line 131
    :cond_9
    :goto_3
    invoke-static {v1, v1, v1, v1}, Lv/f;->f(IIII)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    return p1

    .line 136
    nop

    .line 137
    :sswitch_data_0
    .sparse-switch
        -0x58abd7ba -> :sswitch_6
        -0x58a8e8f5 -> :sswitch_5
        -0x58a8e8f2 -> :sswitch_4
        -0x58a7d764 -> :sswitch_3
        -0x58a21830 -> :sswitch_2
        -0x3468a12f -> :sswitch_1
        -0x34686c8b -> :sswitch_0
    .end sparse-switch

    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public b(J)LS0/I;
    .locals 5

    .line 1
    invoke-virtual {p0, p1, p2}, LA/c;->B(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LS0/I;->k:LS0/G;

    .line 8
    .line 9
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v1, p0, LA/c;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lq0/a;

    .line 23
    .line 24
    iget-wide v1, v0, Lq0/a;->d:J

    .line 25
    .line 26
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    cmp-long v3, v1, v3

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    cmp-long p1, p1, v1

    .line 36
    .line 37
    if-gez p1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object p1, LS0/I;->k:LS0/G;

    .line 41
    .line 42
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_2
    :goto_0
    iget-object p1, v0, Lq0/a;->a:LS0/I;

    .line 46
    .line 47
    return-object p1
.end method

.method public c(LP/l;JJLjava/io/IOException;I)LA0/g;
    .locals 0

    .line 1
    iget p2, p0, LA/c;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ly/d;

    .line 9
    .line 10
    iget-object p1, p1, Ly/d;->k:Ly/g;

    .line 11
    .line 12
    invoke-virtual {p1, p6}, Ly/g;->z(Ljava/io/IOException;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, LP/p;->n:LA0/g;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_0
    check-cast p1, LH/g;

    .line 19
    .line 20
    iget-object p2, p0, LA/c;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p2, LH/v;

    .line 23
    .line 24
    iget-boolean p3, p2, LH/v;->B:Z

    .line 25
    .line 26
    if-nez p3, :cond_0

    .line 27
    .line 28
    iput-object p6, p2, LH/v;->t:Ljava/io/IOException;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p6}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    instance-of p3, p3, Ljava/net/BindException;

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    iget p1, p2, LH/v;->D:I

    .line 40
    .line 41
    add-int/lit8 p3, p1, 0x1

    .line 42
    .line 43
    iput p3, p2, LH/v;->D:I

    .line 44
    .line 45
    const/4 p2, 0x3

    .line 46
    if-ge p1, p2, :cond_2

    .line 47
    .line 48
    sget-object p1, LP/p;->m:LA0/g;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p3, LB/y;

    .line 52
    .line 53
    iget-object p1, p1, LH/g;->k:LH/z;

    .line 54
    .line 55
    iget-object p1, p1, LH/z;->b:Landroid/net/Uri;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p3, p1, p6}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    iput-object p3, p2, LH/v;->u:LB/y;

    .line 65
    .line 66
    :cond_2
    :goto_0
    sget-object p1, LP/p;->n:LA0/g;

    .line 67
    .line 68
    :goto_1
    return-object p1

    .line 69
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(Lq0/a;J)Z
    .locals 10

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-wide v1, p1, Lq0/a;->b:J

    .line 6
    .line 7
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long v5, v1, v3

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x1

    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    move v5, v7

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v5, v6

    .line 21
    :goto_0
    invoke-static {v5}, Lr/k;->c(Z)V

    .line 22
    .line 23
    .line 24
    cmp-long v5, v1, p2

    .line 25
    .line 26
    if-gtz v5, :cond_2

    .line 27
    .line 28
    iget-wide v8, p1, Lq0/a;->d:J

    .line 29
    .line 30
    cmp-long v3, v8, v3

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    cmp-long v3, p2, v8

    .line 35
    .line 36
    if-gez v3, :cond_2

    .line 37
    .line 38
    :cond_1
    move v3, v7

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v3, v6

    .line 41
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    sub-int/2addr v4, v7

    .line 46
    :goto_2
    if-ltz v4, :cond_5

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Lq0/a;

    .line 53
    .line 54
    iget-wide v8, v5, Lq0/a;->b:J

    .line 55
    .line 56
    cmp-long v5, v1, v8

    .line 57
    .line 58
    if-ltz v5, :cond_3

    .line 59
    .line 60
    add-int/2addr v4, v7

    .line 61
    invoke-virtual {v0, v4, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return v3

    .line 65
    :cond_3
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Lq0/a;

    .line 70
    .line 71
    iget-wide v8, v5, Lq0/a;->b:J

    .line 72
    .line 73
    cmp-long v5, v8, p2

    .line 74
    .line 75
    if-gtz v5, :cond_4

    .line 76
    .line 77
    move v3, v6

    .line 78
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    invoke-virtual {v0, v6, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return v3
.end method

.method public e(Ljava/lang/String;Ll1/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lc1/g;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lc1/g;->b(Ljava/lang/String;Ll1/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f()V
    .locals 7

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR/g;

    .line 4
    .line 5
    iget-object v1, v0, LR/g;->Y0:Landroid/view/Surface;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-object v2, v0, LR/g;->N0:LR/y;

    .line 10
    .line 11
    iget-object v3, v2, LR/y;->a:Landroid/os/Handler;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    new-instance v6, LR/x;

    .line 20
    .line 21
    invoke-direct {v6, v2, v1, v4, v5}, LR/x;-><init>(LR/y;Ljava/lang/Object;J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, v0, LR/g;->b1:Z

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public g(Ljava/lang/String;Ljava/nio/ByteBuffer;Ll1/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lc1/g;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lc1/g;->g(Ljava/lang/String;Ljava/nio/ByteBuffer;Ll1/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public h()V
    .locals 3

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR/g;

    .line 4
    .line 5
    iget-object v1, v0, LR/g;->Y0:Landroid/view/Surface;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v1, v2}, LR/g;->H0(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public i(J)J
    .locals 12

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-wide/high16 v2, -0x8000000000000000L

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lq0/a;

    .line 20
    .line 21
    iget-wide v4, v4, Lq0/a;->b:J

    .line 22
    .line 23
    cmp-long v4, p1, v4

    .line 24
    .line 25
    if-gez v4, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lq0/a;

    .line 32
    .line 33
    iget-wide p1, p1, Lq0/a;->b:J

    .line 34
    .line 35
    return-wide p1

    .line 36
    :cond_1
    const/4 v1, 0x1

    .line 37
    move v4, v1

    .line 38
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    if-ge v4, v5, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Lq0/a;

    .line 54
    .line 55
    iget-wide v8, v5, Lq0/a;->b:J

    .line 56
    .line 57
    iget-wide v10, v5, Lq0/a;->b:J

    .line 58
    .line 59
    cmp-long v5, p1, v8

    .line 60
    .line 61
    if-gez v5, :cond_3

    .line 62
    .line 63
    sub-int/2addr v4, v1

    .line 64
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lq0/a;

    .line 69
    .line 70
    iget-wide v0, v0, Lq0/a;->d:J

    .line 71
    .line 72
    cmp-long v2, v0, v6

    .line 73
    .line 74
    if-eqz v2, :cond_2

    .line 75
    .line 76
    cmp-long p1, v0, p1

    .line 77
    .line 78
    if-lez p1, :cond_2

    .line 79
    .line 80
    cmp-long p1, v0, v10

    .line 81
    .line 82
    if-gez p1, :cond_2

    .line 83
    .line 84
    return-wide v0

    .line 85
    :cond_2
    return-wide v10

    .line 86
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    invoke-static {v0}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lq0/a;

    .line 94
    .line 95
    iget-wide v0, v0, Lq0/a;->d:J

    .line 96
    .line 97
    cmp-long v4, v0, v6

    .line 98
    .line 99
    if-eqz v4, :cond_5

    .line 100
    .line 101
    cmp-long p1, p1, v0

    .line 102
    .line 103
    if-gez p1, :cond_5

    .line 104
    .line 105
    return-wide v0

    .line 106
    :cond_5
    return-wide v2
.end method

.method public j(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lc1/g;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, p2, v1}, Lc1/g;->g(Ljava/lang/String;Ljava/nio/ByteBuffer;Ll1/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public k(J)J
    .locals 8

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    if-nez v1, :cond_7

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lq0/a;

    .line 22
    .line 23
    iget-wide v4, v1, Lq0/a;->b:J

    .line 24
    .line 25
    cmp-long v1, p1, v4

    .line 26
    .line 27
    if-gez v1, :cond_0

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_0
    const/4 v1, 0x1

    .line 31
    move v4, v1

    .line 32
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-ge v4, v5, :cond_4

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Lq0/a;

    .line 43
    .line 44
    iget-wide v5, v5, Lq0/a;->b:J

    .line 45
    .line 46
    cmp-long v7, p1, v5

    .line 47
    .line 48
    if-nez v7, :cond_1

    .line 49
    .line 50
    return-wide v5

    .line 51
    :cond_1
    if-gez v7, :cond_3

    .line 52
    .line 53
    sub-int/2addr v4, v1

    .line 54
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lq0/a;

    .line 59
    .line 60
    iget-wide v4, v0, Lq0/a;->d:J

    .line 61
    .line 62
    cmp-long v1, v4, v2

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    cmp-long p1, v4, p1

    .line 67
    .line 68
    if-gtz p1, :cond_2

    .line 69
    .line 70
    return-wide v4

    .line 71
    :cond_2
    iget-wide p1, v0, Lq0/a;->b:J

    .line 72
    .line 73
    return-wide p1

    .line 74
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-static {v0}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lq0/a;

    .line 82
    .line 83
    iget-wide v4, v0, Lq0/a;->d:J

    .line 84
    .line 85
    cmp-long v1, v4, v2

    .line 86
    .line 87
    if-eqz v1, :cond_6

    .line 88
    .line 89
    cmp-long p1, p1, v4

    .line 90
    .line 91
    if-gez p1, :cond_5

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_5
    return-wide v4

    .line 95
    :cond_6
    :goto_1
    iget-wide p1, v0, Lq0/a;->b:J

    .line 96
    .line 97
    return-wide p1

    .line 98
    :cond_7
    :goto_2
    return-wide v2
.end method

.method public l(LP/l;JJ)V
    .locals 2

    .line 1
    iget p2, p0, LA/c;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ly/d;

    .line 9
    .line 10
    sget-object p2, LQ/b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter p2

    .line 13
    :try_start_0
    sget-boolean p3, LQ/b;->c:Z

    .line 14
    .line 15
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    new-instance p2, Ljava/io/IOException;

    .line 19
    .line 20
    new-instance p3, Ljava/util/ConcurrentModificationException;

    .line 21
    .line 22
    invoke-direct {p3}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p2, p3}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p1, Ly/d;->k:Ly/g;

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ly/g;->z(Ljava/io/IOException;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p1}, Ly/d;->b()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p1

    .line 41
    :pswitch_0
    check-cast p1, LH/g;

    .line 42
    .line 43
    iget-object p2, p0, LA/c;->k:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p2, LH/v;

    .line 46
    .line 47
    invoke-virtual {p2}, LH/v;->p()J

    .line 48
    .line 49
    .line 50
    move-result-wide p3

    .line 51
    iget-object p5, p2, LH/v;->n:Ljava/util/ArrayList;

    .line 52
    .line 53
    const-wide/16 v0, 0x0

    .line 54
    .line 55
    cmp-long p3, p3, v0

    .line 56
    .line 57
    if-nez p3, :cond_1

    .line 58
    .line 59
    iget-boolean p1, p2, LH/v;->E:Z

    .line 60
    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    invoke-static {p2}, LH/v;->e(LH/v;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_1
    const/4 p3, 0x0

    .line 68
    :goto_1
    invoke-virtual {p5}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    if-ge p3, p4, :cond_3

    .line 73
    .line 74
    invoke-virtual {p5, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p4

    .line 78
    check-cast p4, LH/u;

    .line 79
    .line 80
    iget-object v0, p4, LH/u;->a:LH/t;

    .line 81
    .line 82
    iget-object v0, v0, LH/t;->b:LH/g;

    .line 83
    .line 84
    if-ne v0, p1, :cond_2

    .line 85
    .line 86
    invoke-virtual {p4}, LH/u;->a()V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    :goto_2
    iget-object p1, p2, LH/v;->m:LH/q;

    .line 94
    .line 95
    const/4 p2, 0x1

    .line 96
    iput p2, p1, LH/q;->x:I

    .line 97
    .line 98
    :cond_4
    :goto_3
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public m(LP/l;JJZ)V
    .locals 0

    .line 1
    iget p2, p0, LA/c;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    check-cast p1, LH/g;

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public n(Ljava/lang/Object;Ly1/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p2, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lk/a;

    .line 4
    .line 5
    invoke-interface {p2, p1}, Lk/a;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lu1/g;->a:Lu1/g;

    .line 9
    .line 10
    return-object p1
.end method

.method public o(J)V
    .locals 6

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LA/c;->B(J)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    add-int/lit8 v2, v1, -0x1

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lq0/a;

    .line 19
    .line 20
    iget-wide v2, v2, Lq0/a;->d:J

    .line 21
    .line 22
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v4, v2, v4

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    cmp-long p1, v2, p1

    .line 32
    .line 33
    if-ltz p1, :cond_2

    .line 34
    .line 35
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 36
    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    invoke-virtual {v0, p1, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public p(LA/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public q(Landroid/net/Uri;Lt/j;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LA/c;->k:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 5
    .line 6
    invoke-virtual {v1}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1, p2, v0}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p2, LK/h;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p2, p1}, LK/h;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v1}, LK/d;->e(Lorg/xmlpull/v1/XmlPullParser;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, LK/c;
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    return-object p1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-static {v0, p1}, Lo/D;->b(Ljava/lang/String;Ljava/lang/Exception;)Lo/D;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    throw p1
.end method

.method public r()V
    .locals 4

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    iget-object v1, v0, LH/v;->k:Landroid/os/Handler;

    .line 6
    .line 7
    new-instance v2, LH/s;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-direct {v2, v0, v3}, LH/s;-><init>(LH/v;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public s(LL/e0;)V
    .locals 1

    .line 1
    check-cast p1, LB/u;

    .line 2
    .line 3
    iget-object p1, p0, LA/c;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, LB/m;

    .line 6
    .line 7
    iget-object v0, p1, LB/m;->z:LL/z;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LL/d0;->s(LL/e0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public t()V
    .locals 2

    .line 1
    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 2
    .line 3
    const-string v1, "ProfileInstaller"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LA/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LA/c;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, LH/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {p1, p2}, LS0/r;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, LA/c;->k:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, LS0/v;

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    invoke-static {}, LS0/v;->a()LS0/v;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v0, LA/c;->k:Ljava/lang/Object;

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v1, p1}, LS0/v;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, LS0/C;

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    sget-object v1, LS0/I;->k:LS0/G;

    .line 44
    .line 45
    const-string v1, "expectedSize"

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    invoke-static {v1, v2}, LS0/r;->d(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    new-instance v1, LS0/F;

    .line 52
    .line 53
    invoke-direct {v1, v2}, LS0/C;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v0, LA/c;->k:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, LS0/v;

    .line 59
    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    invoke-static {}, LS0/v;->a()LS0/v;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iput-object v2, v0, LA/c;->k:Ljava/lang/Object;

    .line 67
    .line 68
    :cond_1
    invoke-virtual {v2, p1, v1}, LS0/v;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-virtual {v1, p2}, LS0/C;->b(Ljava/lang/Object;)LS0/C;

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public v(ILjava/lang/Object;)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, ""

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 35
    .line 36
    :goto_0
    const/4 v1, 0x6

    .line 37
    const-string v2, "ProfileInstaller"

    .line 38
    .line 39
    if-eq p1, v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x7

    .line 42
    if-eq p1, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p2, p0, LA/c;->k:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public w(Ljava/util/List;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Ljava/lang/String;

    .line 14
    .line 15
    sget v3, Lr/w;->a:I

    .line 16
    .line 17
    const-string v3, ":\\s?"

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    array-length v3, v2

    .line 25
    if-ne v3, v4, :cond_0

    .line 26
    .line 27
    aget-object v3, v2, v0

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    aget-object v2, v2, v4

    .line 31
    .line 32
    invoke-virtual {p0, v3, v2}, LA/c;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method public y(Lo/w;)LA/j;
    .locals 1

    .line 1
    iget-object v0, p1, Lo/w;->b:Lo/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lo/w;->b:Lo/t;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object p1, LA/j;->a:LA/h;

    .line 12
    .line 13
    return-object p1
.end method

.method public z()Lu/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
