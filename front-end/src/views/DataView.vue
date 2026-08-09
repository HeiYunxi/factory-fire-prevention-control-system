<template>
  <div id="main">
    <el-row style="margin-top: 10px" :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>
            <div style="display: flex;justify-content: space-between;">
              <span>用户分布</span>
              <span style="font-size: small;">系统用户人数：{{ dataNum.userNum }}</span>
            </div>
          </template>
          <div id="barChat" style="height: 260px;width: 100%"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>各类型设备数量</span>
          </template>
          <div id="columnarChat" style="height: 260px"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>设备情况占比</span>
          </template>
          <div id="pieChat" style="height: 260px"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" style="height: 280px;">
      <el-col :span="12">
        <el-card style="height: 100%">
          <div>
            <span style="font-weight: bolder;font-size: 20px">故障设备处理情况</span>
          </div>
          <hr>
          <div id="lineChart" style="width: 100%;height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card style="height: 100%">
          <div>
            <span style="font-weight: bolder;font-size: 20px">烟火识别情况</span>
          </div>
          <hr>
          <div id="lineChart2" style="width: 100%;height: 300px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeMount, reactive } from "vue"
import userApi from "../api/api.js"
import * as echarts from "echarts";


let dataNum = ref({
  manager: 0,
  areaManager: 0,
  publisher: 0,
  visiter: 0,
  userNum: 0
})

onMounted(() => {
  getUserNum();
  Barchart();
  Piechart();
  columnarChart();
  lineChart();
  lineChart2();
});
const getUserNum = async()=>{
  let res = await userApi.getUserNum();
  dataNum.value.userNum = res.data.userNum;
}
const Barchart = async () => {
  let myChart = echarts.init(document.getElementById('barChat'));
  let res = await userApi.getBarData();
  let BarData = res.data.data
  var yData = BarData.map(item => item.roleName)
  var xData = BarData.map(item => item.countNum)
  let option = {
    grid: {
      top: 10,
      left: 75,
      bottom: 0,

    },
    xAxis: {
      type: 'value',
      splitLine: {
        lineStyle: {
          color: 'rgba(77, 128, 254, 0.2)',
          type: 'line',
        },
      },
      axisTick: {
        show: true,
      },
      axisLabel: {
        //  改变x轴字体颜色和大小
        show: true,
        textStyle: {
          fontSize: 16,
        },
      },
    },
    yAxis: [
      {
        type: 'category',
        inverse: true,
        axisLabel: {
          show: true,
          formatter: (params) => {
            console.log(params);
            let str = params.split("-");
            return "{a| " + str[0] + "}";
          },
          rich: {
            a: {
              align: "right",
              padding: 4,
              color: "#666666"
            },
            b: {
              align: "right",
              padding: 4,
              color: "#B5B5B5"
            },
          },
        },
        splitLine: {
          show: false,
        },
        axisTick: {
          show: false,
        },
        axisLine: {
          show: false,
        },
        data: yData,
      },
    ],
    series: [
      {
        name: '',
        type: 'bar',
        zlevel: 1,
        label: {
          show: true,
          position: 'right', // 位置
          color: '#49D6F6',
          fontSize: 14,
          distance: 10, // 距离
          formatter: '{c}人' // 这里是数据展示的时候显示的数据
        }, // 柱子上方的数值
        itemStyle: {
          normal: {
            barBorderRadius: 0,
            color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
              {
                offset: 0,
                color: '#49D6F6',
              },
              {
                offset: 1,
                color: '#49D6F6',
              },
            ]),
          },
        },
        barWidth: 20,
        data: xData,
      },
    ],
  };
  myChart.setOption(option);
}

const Piechart = async () => {
  let myChart = echarts.init(document.getElementById('pieChat'));
  let res = await userApi.getPieData();
  console.log(res.data.data)
  // 后端数据
  const annularList = res.data.data
  // const annularList = [
  //   { value: 33, name: "一班" },
  //   { value: 44, name: "二班" },
  //   { value: 57, name: "三班" },
  //   { value: 62, name: "四班" },
  //   { value: 27, name: "五班" },
  // ];


  // 颜色
  const colorList = {
    关闭: ["#696969", "#6c9fb7"],
    启用故障: ["#ff7c42", "#ed0210"],
    启用正常: ["#13f6cb", "#13f65e"],
    临期: ["#f9c134", "#f68e13"]
  };

  // 组装数据
  const newAnnularList = annularList.map((item) => {
    return {
      ...item,
      itemStyle: {
        color: new echarts.graphic.RadialGradient(0, 0, 1, [
          {
            offset: 0,
            color: colorList[item.name][0],
          },
          {
            offset: 1,
            color: colorList[item.name][1],
          },
        ]),
      },
    };
  });

  // 配置项
  const option = {
    legend: {
      show: false,
      top: "bottom"
    },
    tooltip: {
      show: true,
      formatter: "{b}: {c} 台",
    },
    series: [
      {
        name: "信息上报来源统计事故",
        type: "pie",
        radius: ["40%", "60%"],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 4,
          borderColor: "#fff",
          borderWidth: 2,
        },
        label: {
          show: true,
          position: "outside",
          formatter: (params) => {
            return "{a| " + params.name + "}\n{b| " + params.value + "台}";
          },
          rich: {
            a: {
              align: "left",
              padding: 4,
            },
            b: {
              align: "left",
              padding: 4,
              fontSize: 14,
              fontWeight: 600,
            },
          },
        },
        labelLine: {
          show: true,
          length: 20,
          length2: 30,
        },
        data: newAnnularList,
      },
    ],
  };
  myChart.setOption(option);
}

const columnarChart = async () => {
  let myChart = echarts.init(document.getElementById('columnarChat'));
  let res = await userApi.getColumnarData();
  let ColumnarData = res.data.data
  let option = {
    tooltip: {
      trigger: 'axis',
      formatter: '{a1}<br/>{b1}：{c1}'
    },
    grid: {
      top: 20,
      bottom: 20
    },
    xAxis: {
      data: ColumnarData.map(item => item.name),
      axisLabel: {

        showMinLabel: true,
        fontSize: '10px',

        interval: 0 // 0 表示显示所有标签
      }
    },
    color: ['#ccc', 'red'],
    yAxis: {
      axisLabel: {
        formatter: '{value}'
      }

    },
    series: [
      // 流光效果
      {
        name: '',
        type: 'bar',
        barGap: '-100%',
        // 这里不要超出实际数据
        data: ColumnarData.map(item => item.value),
        itemStyle: {
          // 颜色渐变
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            {
              offset: 0,
              color: '#b1cae640'
            },
            {
              offset: 1,
              color: '#2f88e778'
            }
          ])
        }
      },
      // 背景，要显示的数据
      {
        name: '数量',
        type: 'bar',
        // 充当背景
        z: '-1',
        // 真实数据
        data: ColumnarData.map(item => item.value),
        itemStyle: {
          color: '#14eca4'
        }
      }
    ]
  };

  /*
    先将流光数据变为 0，再将真实数据赋值给流光数据
    每次都执行 setOption 更新数据，实现动画效果
  */
  function run1() {
    let length = option.series[0].data.length;
    let data = new Array(length).fill[0];
    let newD = { series: [{ data }] };
    myChart.setOption(newD);
  }

  function run2() {
    let data = [0, 0, 0, 0, 0, 0];
    let newD = { series: [{ data }] };
    myChart.setOption(newD);
  }

  setInterval(function () {
    run1();
  }, 9000);
  setInterval(function () {
    run2();
  }, 9000);
  myChart.setOption(option)
}

const lineChart = async () => {
  let myChart = echarts.init(document.getElementById('lineChart'));
  let res5 = await userApi.getLineData();
  let LineData = res5.data.data.sort();
  let option = {
    tooltip: {
      trigger: 'axis',
    },
    grid: {
      top: '15%',
      left: '2%',
      right: '4%',
      bottom: '0',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: LineData.map(item => item.finishDate),
      axisLabel: {
        color: '#CFCFCF',
        interval: 0,
        fontSize: 14
      },
      axisTick: {
        show: false
      }
    },
    yAxis: {
      type: 'value',
      axisLabel: {
        show: true,
        color: '#CFCFCF',
        fontSize: 14
      },

      splitLine: {
        show: true,
        lineStyle: {
          width: 0.5,
          color: 'rgba(127, 214, 255, .4)',
          type: 'dashed'
        }
      }
    },
    series: [
      {
        type: 'line',
        showSymbol: false,
        smooth: true,
        // symbolSize: 8,
        lineStyle: {
          color: '#00FFF6'
        },
        itemStyle: {
          color: '#00FFF6',
          borderColor: '#00FFF6',
          borderWidth: 2
        },
        areaStyle: {
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [
              {
                offset: 0.25,
                color: '#00FFF686'
              },
              {
                offset: 1,
                color: '#00FFF600'
              }
            ]
          }
        },
        data: LineData.map(item => item.count)
      }
    ]
  }
  myChart.setOption(option)
}

const lineChart2 = async () => {
  let myChart = echarts.init(document.getElementById('lineChart2'));
  let res5 = await userApi.getLineData2();
  let LineData = res5.data.data.sort();
  let option = {
    tooltip: {
      trigger: 'axis',
    },
    grid: {
      top: '15%',
      left: '2%',
      right: '4%',
      bottom: '0',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: LineData.map(item => item.create_time),
      axisLabel: {
        color: '#CFCFCF',
        interval: 0,
        fontSize: 14
      },
      axisTick: {
        show: false
      }
    },
    yAxis: {
      type: 'value',
      axisLabel: {
        show: true,
        color: '#CFCFCF',
        fontSize: 14
      },

      splitLine: {
        show: true,
        lineStyle: {
          width: 0.5,
          color: 'rgba(127, 214, 255, .4)',
          type: 'dashed'
        }
      }
    },
    series: [
      {
        type: 'line',
        showSymbol: false,
        smooth: true,
        // symbolSize: 8,
        lineStyle: {
          color: '#00FFF6'
        },
        itemStyle: {
          color: '#00FFF6',
          borderColor: '#00FFF6',
          borderWidth: 2
        },
        areaStyle: {
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [
              {
                offset: 0.25,
                color: '#00FFF686'
              },
              {
                offset: 1,
                color: '#00FFF600'
              }
            ]
          }
        },
        data: LineData.map(item => item.count)
      }
    ]
  }
  myChart.setOption(option)
}

</script>

<style scoped>
.head_div {
  height: 100%;
  background-color: #337ecc;
  text-align: center;
  position: relative;
  top: -25%;
  border-radius: 10px;
}

.head_div h3 {
  position: relative;
  top: 13%;
}

.el-row {
  margin-bottom: 20px;
}

.el-row:last-child {
  margin-bottom: 0;
}

.el-col {
  border-radius: 4px;
  padding-left: 20px;
}


.grid-content {
  border-radius: 4px;
  min-height: 36px;
}

template {
  overflow-y: scroll;
}
</style>