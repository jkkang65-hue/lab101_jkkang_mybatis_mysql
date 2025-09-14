package egovframework.example.sample.service.impl;

import java.util.List;

import egovframework.example.sample.service.SampleDefaultVO;
import egovframework.rte.psl.dataaccess.mapper.Mapper;

@Mapper("sampleMapper")
public interface SampleMapper {
	
	List<?> selectSampleList(SampleDefaultVO searchVO) throws Exception;
	
	int selectSampleListTotCnt(SampleDefaultVO searchVO);
}
