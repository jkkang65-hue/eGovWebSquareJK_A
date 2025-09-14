package egovframework.jkkang.service.impl;

import java.util.List;
import java.util.Map;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

@Mapper("sampleMapper")
public interface SampleMapper {
	
	@SuppressWarnings("rawtypes")
	Map getUserInfo() throws Exception;
	
	@SuppressWarnings("rawtypes")
	public List selectCodeList(Map param) throws Exception;
	
//	List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception;
//	
//	int selectSampleListTotCnt(SampleDefaultVO searchVO);
}
