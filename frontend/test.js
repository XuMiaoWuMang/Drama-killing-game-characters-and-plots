// 测试获取剧本列表的响应格式
async function testScriptList() {
  try {
    const response = await axios.post('/api/script/list/page', {
      current: 1,
      pageSize: 10
    })
    console.log('剧本列表响应:', response)
  } catch (error) {
    console.error('测试失败:', error)
  }
}

testScriptList()